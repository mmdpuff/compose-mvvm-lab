package com.mmdpuff.composemvvmlab.viewmodel.manifest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.model.manifest.Manifest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

data class ManifestUiState(
    val manifest: Manifest? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class ManifestViewModel : ViewModel() {

    private val repository = ManifestRepository()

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
                val manifest = withContext(Dispatchers.IO) {
                    repository.getManifest()
                }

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