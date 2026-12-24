package com.mmdpuff.composemvvmlab.model.catalog

import kotlinx.serialization.Serializable

@Serializable
data class Name(
    val en: String,
    val fa: String
)
