package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Links(
    val documentation: String,
    val github: String,
    val releases: String,
    val website: String
)
