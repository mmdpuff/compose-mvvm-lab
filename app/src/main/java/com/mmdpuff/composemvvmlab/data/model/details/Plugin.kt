package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Plugin(
    val id: String,
    val version: String
)
