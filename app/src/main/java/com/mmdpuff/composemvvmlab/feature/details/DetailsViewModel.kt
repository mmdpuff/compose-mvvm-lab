package com.mmdpuff.composemvvmlab.feature.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.core.network.ApiServies
import com.mmdpuff.composemvvmlab.data.model.details.Details
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailsUiState(
    var details: Details? = null,
    var error: String? = null,
    val isloading: Boolean = false
)

class DetailsViewModel(private val api: ApiServies) : ViewModel() {
    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState = _uiState.asStateFlow()


    fun FetchDetails(id: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isloading = true,
                    error = null
                )
            }
            try {
                val details = api.getDetails(id)
                _uiState.update {
                    it.copy(
                        details = details,
                        isloading = false,
                        error = null
                    )
                }
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isloading = false,
                        error = exception.message ?: "Unknown error occurred"
                    )
                }
            }
        }
    }

}
