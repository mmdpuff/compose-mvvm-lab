package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Alternative(
    val name: String,
    val reason: Reason,
    val url: String
)
