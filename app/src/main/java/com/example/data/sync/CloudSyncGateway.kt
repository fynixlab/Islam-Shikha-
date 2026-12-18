package com.example.data.sync

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class CloudSyncStatus {
    OFFLINE_LOCAL_READY,
    SYNCING,
    SYNCED
}

/**
 * Clean abstraction layer prepared for Firebase Firestore & Firebase Auth integration.
 * Currently backed by offline-first Room + DataStore persistence so all features work
 * seamlessly without requiring network connectivity or sign-in.
 */
interface CloudSyncGateway {
    val status: StateFlow<CloudSyncStatus>
    suspend fun pushLocalSnapshot(): Result<Unit>
    suspend fun pullCloudSnapshot(): Result<Unit>
}

class LocalOnlyCloudSyncGateway : CloudSyncGateway {
    private val _status = MutableStateFlow(CloudSyncStatus.OFFLINE_LOCAL_READY)
    override val status: StateFlow<CloudSyncStatus> = _status.asStateFlow()

    override suspend fun pushLocalSnapshot(): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun pullCloudSnapshot(): Result<Unit> {
        return Result.success(Unit)
    }
}
