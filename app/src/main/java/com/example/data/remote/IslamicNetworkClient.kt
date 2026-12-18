package com.example.data.remote

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class AlQuranMultiEditionResponse(
    val code: Int,
    val status: String,
    val data: List<AlQuranEditionData>?
)

@JsonClass(generateAdapter = true)
data class AlQuranEditionData(
    val number: Int,
    val ayahs: List<AlQuranAyahDto>
)

@JsonClass(generateAdapter = true)
data class AlQuranAyahDto(
    val numberInSurah: Int,
    val text: String
)

interface AlQuranCloudApi {
    @GET("v1/surah/{surahNumber}/editions/quran-uthmani,bn.bengali,en.sahih,en.transliteration")
    suspend fun getSurahEditions(
        @Path("surahNumber") surahNumber: Int
    ): AlQuranMultiEditionResponse
}

@JsonClass(generateAdapter = true)
data class OverpassResponse(
    val elements: List<OverpassElement>?
)

@JsonClass(generateAdapter = true)
data class OverpassElement(
    val id: Long,
    val lat: Double?,
    val lon: Double?,
    val tags: Map<String, String>?
)

interface OverpassApi {
    @FormUrlEncoded
    @POST("api/interpreter")
    suspend fun queryNearbyMosques(
        @Field("data") query: String
    ): OverpassResponse
}

@JsonClass(generateAdapter = true)
data class TafsirSurahResponse(
    val ayahs: List<TafsirAyahDto>?
)

@JsonClass(generateAdapter = true)
data class TafsirAyahDto(
    val ayah: Int,
    val surah: Int,
    val text: String
)

interface TafsirApi {
    @GET("gh/spa5k/tafsir_api@main/tafsir/{edition}/{surahNumber}.json")
    suspend fun getSurahTafsir(
        @Path("edition") edition: String,
        @Path("surahNumber") surahNumber: Int
    ): TafsirSurahResponse
}

object IslamicNetworkClient {
    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val okHttp: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(25, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()

    val downloadClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .callTimeout(0, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()

    val quranApi: AlQuranCloudApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.alquran.cloud/")
            .client(okHttp)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(AlQuranCloudApi::class.java)
    }

    val overpassApi: OverpassApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://overpass-api.de/")
            .client(okHttp)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(OverpassApi::class.java)
    }

    val tafsirApi: TafsirApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://cdn.jsdelivr.net/")
            .client(okHttp)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(TafsirApi::class.java)
    }
}
