package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.CloudAppConfig
import com.example.data.model.CloudHadith
import com.example.data.model.CloudNotification
import com.example.data.model.CloudSponsor
import com.example.data.model.CloudStatus
import com.example.data.remote.CloudContentRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface CloudUiState<out T> {
    data object Loading : CloudUiState<Nothing>
    data class Success<T>(val data: T) : CloudUiState<T>
    data class Error(val message: String) : CloudUiState<Nothing>
}

class UserCloudViewModel(
    private val repository: CloudContentRepository,
    initialLanguageCode: String
) : ViewModel() {

    val activeCloudHadiths: StateFlow<CloudUiState<List<CloudHadith>>> =
        repository.observeActiveCloudHadiths()
            .asUiState("observeActiveCloudHadiths")
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudUiState.Loading
            )

    val activeCloudStatuses: StateFlow<CloudUiState<List<CloudStatus>>> =
        repository.observeActiveCloudStatuses()
            .asUiState("observeActiveCloudStatuses")
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudUiState.Loading
            )

    val activeCloudSponsors: StateFlow<CloudUiState<List<CloudSponsor>>> =
        repository.observeActiveCloudSponsors()
            .asUiState("observeActiveCloudSponsors")
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudUiState.Loading
            )

    val activeCloudNotifications: StateFlow<CloudUiState<List<CloudNotification>>> =
        repository.observeActiveCloudNotifications()
            .asUiState("observeActiveCloudNotifications")
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudUiState.Loading
            )

    val appConfig: StateFlow<CloudAppConfig?> =
        repository.observeAppConfig()
            .catch { error ->
                val firestoreError = unwrapFirestoreException(error)
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(TAG, "Error observing app_config", firestoreError ?: error)
                emit(null)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = null
            )

    init {
        syncUserProfile(initialLanguageCode)
    }

    fun syncUserProfile(appLanguageCode: String) {
        viewModelScope.launch {
            repository.upsertCurrentUserProfile(appLanguageCode)
        }
    }

    private fun <T> Flow<T>.asUiState(label: String): Flow<CloudUiState<T>> =
        this.map<T, CloudUiState<T>> { CloudUiState.Success(it) }
            .catch { error ->
                val firestoreError = unwrapFirestoreException(error)
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error in $label", rootError)
                emit(CloudUiState.Error(rootError.localizedMessage ?: "Cloud sync error"))
            }

    private fun unwrapFirestoreException(error: Throwable): FirebaseFirestoreException? =
        generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()

    private companion object {
        const val TAG = "UserCloudVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
