package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Installation(
    val artifacts: List<Artifact>,
    val configurationSteps: List<ConfigurationStep>,
    val defaultArtifactId: String,
    val defaultSourceSet: String,
    val plugins: List<Plugin>,
    val repositories: List<String>,
    val type: String,
    val versionAlias: String
)
