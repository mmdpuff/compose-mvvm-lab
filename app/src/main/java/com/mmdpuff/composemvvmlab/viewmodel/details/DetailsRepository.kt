package com.mmdpuff.composemvvmlab.viewmodel.details

import com.mmdpuff.composemvvmlab.api.retorfit.RetrifitClient
import com.mmdpuff.composemvvmlab.model.details.Details


class DetailsRepository {
    suspend fun getDetails(id: String): Details {
        return RetrifitClient.api.getDetails(id)
    }
}