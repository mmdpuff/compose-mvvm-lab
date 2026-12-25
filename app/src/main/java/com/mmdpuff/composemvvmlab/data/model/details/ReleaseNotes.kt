package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class ReleaseNotes(
    val en: String,
    val fa: String
)
