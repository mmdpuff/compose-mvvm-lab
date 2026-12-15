package com.mmdpuff.composemvvmlab.api.retorfit

import com.mmdpuff.composemvvmlab.model.catalog.Catalog
import com.mmdpuff.composemvvmlab.model.manifest.Manifest
import retrofit2.http.GET


interface ApiServies {
    @GET("manifest.json")
    suspend fun getManifest(): Manifest

    @GET("catalog.json")
    suspend fun getCatalog(): Catalog
}