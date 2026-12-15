package com.mmdpuff.composemvvmlab.viewmodel.catalog

import com.mmdpuff.composemvvmlab.api.retorfit.RetrifitClient
import com.mmdpuff.composemvvmlab.model.catalog.Catalog


class CatalogRepository {
    suspend fun getCatalog(): Catalog {
        return RetrifitClient.api.getCatalog()
    }
}