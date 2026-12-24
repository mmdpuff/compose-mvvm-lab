package com.mmdpuff.composemvvmlab.core.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiServies(private val client: HttpClient) {
    suspend fun getManifest(): com.mmdpuff.composemvvmlab.data.model.manifest.Manifest {
        return client.get("manifest.json") {

        }.body()
    }

    suspend fun getCatalog(): com.mmdpuff.composemvvmlab.data.model.catalog.Catalog {
        return client.get("catalog.json").body()

    }
}
