package com.mmdpuff.composemvvmlab.api.ktor

import com.mmdpuff.composemvvmlab.model.catalog.Catalog
import com.mmdpuff.composemvvmlab.model.manifest.Manifest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiServies(private val client: HttpClient) {
    suspend fun getManifest(): Manifest {
        return client.get("manifest.json") {

        }.body()
    }

    suspend fun getCatalog(): Catalog {
        return client.get("catalog.json").body()

    }
}
