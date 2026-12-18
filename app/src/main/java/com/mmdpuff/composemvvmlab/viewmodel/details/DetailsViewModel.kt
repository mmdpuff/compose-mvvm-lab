package com.mmdpuff.composemvvmlab.viewmodel.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.api.retorfit.RetrifitClient
import com.mmdpuff.composemvvmlab.model.details.Details
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailsUiState(
    var details: Details? = null,
    var error: String? = null,
    val isloading: Boolean = false
)

class DetailsViewModel : ViewModel() {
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
                val details = RetrifitClient.api.getDetails(id)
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