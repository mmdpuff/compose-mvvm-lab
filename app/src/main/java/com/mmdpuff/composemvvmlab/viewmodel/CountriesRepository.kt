package com.mmdpuff.composemvvmlab.viewmodel

import com.mmdpuff.composemvvmlab.api.retorfit.RetrifitClient
import com.mmdpuff.composemvvmlab.model.ContriesItem

class CountriesRepository {
    suspend fun getCountries(): List<ContriesItem> {
        return RetrifitClient.api.getCountries()
    }
}