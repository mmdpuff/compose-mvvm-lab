package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Artifact(
    val alias: String,
    val artifactId: String,
    val availableVersions: List<String>,
    val configuration: String,
    val groupId: String,
    val id: String,
    val name: String,
    val platforms: List<String>,
    val repository: String,
    val sourceSets: List<String>
)
