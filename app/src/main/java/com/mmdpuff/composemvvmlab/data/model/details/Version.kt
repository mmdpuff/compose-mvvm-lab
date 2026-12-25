package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Version(
    val channel: String? = "",
    val releaseNotes: ReleaseNotes,
    val releaseUrl: String? = "",
    val releasedAt: String? = "",
    val version: String? = ""
)
