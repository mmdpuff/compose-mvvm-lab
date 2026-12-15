package com.mmdpuff.composemvvmlab.viewmodel.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.model.catalog.Catalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

data class CatalogUiState(
    val catalog: Catalog? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class HomeViewModel : ViewModel() {

    private val repository = CatalogRepository()

    private val _uiState = MutableStateFlow(CatalogUiState())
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
                val catalog = withContext(Dispatchers.IO) {
                    repository.getCatalog()
                }

                _uiState.update {
                    it.copy(
                        catalog = catalog,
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