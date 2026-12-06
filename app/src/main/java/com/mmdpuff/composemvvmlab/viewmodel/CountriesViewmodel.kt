package com.mmdpuff.composemvvmlab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmdpuff.composemvvmlab.model.ContriesItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CountriesViewmodel : ViewModel() {
    private val repository: CountriesRepository = CountriesRepository()
    private val _countries = MutableStateFlow<List<ContriesItem>>(emptyList())
    var countries = _countries.asStateFlow()

    private val _lodaing = MutableStateFlow(false)
    var lodaing = _lodaing.asStateFlow()

    init {
        fetch()
    }

    fun fetch() {
        viewModelScope.launch {
            _lodaing.value = false
            try {
                _countries.value = withContext(Dispatchers.IO) {
                    repository.getCountries()
                }
            } finally {
                _lodaing.value = true
            }
        }
    }
}