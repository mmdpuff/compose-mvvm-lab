package com.mmdpuff.composemvvmlab.core.network

import com.mmdpuff.composemvvmlab.data.model.catalog.Catalog
import com.mmdpuff.composemvvmlab.data.model.details.Details
import com.mmdpuff.composemvvmlab.data.model.manifest.Manifest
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

    suspend fun getDetails(id: String): Details {
        return client.get("libraries/$id.json").body()
    }
}
