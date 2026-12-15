package com.mmdpuff.composemvvmlab.model.catalog

data class Catalog(
    val categories: List<Category>,
    val dataVersion: String,
    val libraries: List<Library>,
    val schemaVersion: Int
)