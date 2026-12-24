package com.mmdpuff.composemvvmlab.model.catalog

import kotlinx.serialization.Serializable

@Serializable
data class Summary(
    val en: String,
    val fa: String
)
