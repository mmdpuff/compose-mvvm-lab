package com.mmdpuff.composemvvmlab.feature.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.core.network.ApiServies
import com.mmdpuff.composemvvmlab.data.model.manifest.Manifest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

data class ManifestUiState(
    val manifest: Manifest? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class ManifestViewModel(private val api: ApiServies) : ViewModel() {

    private val _uiState = MutableStateFlow(ManifestUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchManifest()
    }

    fun fetchManifest() {
        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                val manifest = api.getManifest()

                _uiState.update {
                    it.copy(
                        manifest = manifest,
                        isLoading = false,
                        error = null
                    )
                }

            } catch (exception: CancellationException) {
                throw exception

            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = exception.message ?: "Unknown error occurred"
                    )
                }
            }
        }
    }
}
