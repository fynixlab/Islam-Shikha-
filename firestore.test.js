const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_uid_1";
const BOB_UID = "bob_uid_2";
const ADMIN_UID = "admin_uid_main";
const ADMIN_EMAIL = "nskskkskssd@gmail.com";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function adminContext(verified = true) {
  return testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: verified,
  });
}

test("Unauthenticated context: denied on all collections", async () => {
  const db = testEnv.unauthenticatedContext().firestore();
  await assertFails(db.collection("users").get());
  await assertFails(db.collection("users").doc(ALICE_UID).get());
  await assertFails(db.collection("cloud_hadiths").where("active", "==", true).get());
  await assertFails(db.collection("cloud_statuses").where("active", "==", true).get());
  await assertFails(db.collection("cloud_sponsors").where("active", "==", true).get());
  await assertFails(db.collection("cloud_notifications").where("active", "==", true).get());
  await assertFails(db.collection("app_config").doc("main").get());
});

test("Email spoofing test: unverified admin email is rejected", async () => {
  const spoofDb = adminContext(false).firestore();
  const now = new Date(Date.now() - 1000);
  await assertFails(
    spoofDb.collection("cloud_hadiths").doc("hadith_spoof").set({
      categoryKey: "prayer",
      arabic: "الصلاة عماد الدين",
      translationBn: "নামাজ দ্বীনের খুঁটি",
      translationEn: "Prayer is the pillar of religion",
      narratorBn: "বর্ণনায়: উমর (রা.)",
      narratorEn: "Narrated by Umar (RA)",
      reference: "Baihaqi",
      verificationCode: "verified",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(spoofDb.collection("users").get());
});

test("Users collection: PII isolation, partial update, and admin analytics listing", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@example.com", email_verified: true }).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID, { email: "bob@example.com", email_verified: true }).firestore();
  const adminDb = adminContext(true).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      email: "alice@example.com",
      appLanguage: "bn",
      lastActiveAt: created,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Alice Akter",
      lastActiveAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertSucceeds(
    bobDb.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      email: "bob@example.com",
      appLanguage: "en",
      lastActiveAt: created,
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(aliceDb.collection("users").get());

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      role: "admin",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  const snap = await assertSucceeds(adminDb.collection("users").get());
  if (snap.size !== 2) {
    throw new Error(`Expected 2 users, got ${snap.size}`);
  }
});

test("Cloud Hadiths & Statuses: Admin CRUD and user active=true filtering", async () => {
  const adminDb = adminContext(true).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    adminDb.collection("cloud_hadiths").doc("h_cloud_1").set({
      categoryKey: "prayer",
      arabic: "بُنِيَ الإِسْلامُ عَلَى خَمْسٍ",
      translationBn: "ইসলামের ভিত্তি পাঁচটি বিষয়ের ওপর প্রতিষ্ঠিত।",
      translationEn: "Islam is built upon five pillars.",
      narratorBn: "বর্ণনায়: ইবনে উমর (রা.)",
      narratorEn: "Narrated by Ibn Umar (RA)",
      reference: "Sahih al-Bukhari 8",
      verificationCode: "verified",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("cloud_hadiths").where("active", "==", true).get());
  await assertFails(aliceDb.collection("cloud_hadiths").get());
  await assertFails(aliceDb.collection("cloud_hadiths").doc("h_cloud_1").update({ translationBn: "Hacked" }));

  await assertSucceeds(
    adminDb.collection("cloud_statuses").doc("status_1").set({
      titleBn: "জুম্মার দিনের সুন্নাহ",
      titleEn: "Friday Sunnah Reminder",
      bodyBn: "আজ পবিত্র জুম্মার দিন।",
      bodyEn: "Today is Friday.",
      arabicText: "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ",
      category: "jummah",
      reference: "Sunan Abi Dawud 1047",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("cloud_statuses").where("active", "==", true).get());
  await assertFails(aliceDb.collection("cloud_statuses").get());
});

test("Cloud Sponsors, Broadcast Notifications & App Config: Admin control and URL safety", async () => {
  const adminDb = adminContext(true).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  // Reject unsafe non-HTTPS sponsor URL
  await assertFails(
    adminDb.collection("cloud_sponsors").doc("bad_sponsor").set({
      sponsorName: "Bad",
      titleBn: "Test",
      titleEn: "Test",
      descriptionBn: "Desc",
      descriptionEn: "Desc",
      ctaLabelBn: "Open",
      ctaLabelEn: "Open",
      targetUrl: "javascript:alert(1)",
      placement: "home",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid HTTPS sponsor succeeds
  await assertSucceeds(
    adminDb.collection("cloud_sponsors").doc("sponsor_1").set({
      sponsorName: "Halal Mart",
      titleBn: "রমজানের বিশেষ কালেকশন",
      titleEn: "Ramadan Special Collection",
      descriptionBn: "সুন্নাহ পণ্য ও আতর।",
      descriptionEn: "Sunnah essentials & attar.",
      ctaLabelBn: "ভিজিট করুন",
      ctaLabelEn: "Visit Now",
      targetUrl: "https://example.com/ramadan",
      placement: "home",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("cloud_sponsors").where("active", "==", true).get());
  await assertFails(aliceDb.collection("cloud_sponsors").get());
  await assertFails(aliceDb.collection("cloud_sponsors").doc("sponsor_1").delete());

  // Broadcast notification (e.g., Ramadan start)
  await assertSucceeds(
    adminDb.collection("cloud_notifications").doc("notif_ramadan_1").set({
      titleBn: "পবিত্র রমজান শুরু হয়েছে",
      titleEn: "Ramadan Has Begun",
      bodyBn: "রোজার নিয়ত ও সেহরির সময় দেখে নিন।",
      bodyEn: "Check tonight's Sehri time and Ramadan schedule.",
      category: "ramadan",
      active: true,
      createdBy: ADMIN_UID,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("cloud_notifications").where("active", "==", true).get());
  await assertFails(aliceDb.collection("cloud_notifications").get());
  await assertFails(aliceDb.collection("cloud_notifications").doc("notif_ramadan_1").update({ active: false }));

  // App config with sponsorBannerEnabled
  await assertSucceeds(
    adminDb.collection("app_config").doc("main").set({
      announcementBn: "নতুন হাদিস যুক্ত হয়েছে।",
      announcementEn: "New Hadiths added.",
      announcementEnabled: true,
      sponsorBannerEnabled: true,
      featuredStatusBn: "সর্বদা সত্য বলুন।",
      featuredStatusEn: "Always speak the truth.",
      supportEmail: ADMIN_EMAIL,
      updatedBy: ADMIN_UID,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("app_config").doc("main").get());
  await assertFails(aliceDb.collection("app_config").get());
});
