package com.mmdpuff.composemvvmlab.model.details

data class Version(
    val channel: String,
    val releaseNotes: ReleaseNotes,
    val releaseUrl: String,
    val releasedAt: Any,
    val version: String
)