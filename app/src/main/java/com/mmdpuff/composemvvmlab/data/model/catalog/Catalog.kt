package com.mmdpuff.composemvvmlab.data.model.catalog

import kotlinx.serialization.Serializable


@Serializable
data class Catalog(
    val categories: List<Category>,
    val dataVersion: String,
    val libraries: List<Library>,
    val schemaVersion: Int
)
