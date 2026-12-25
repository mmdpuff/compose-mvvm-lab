package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Example(
    val code: String? = "",
    val id: String? = "",
    val language: String? = "",
    val requiredArtifactIds: List<String> = listOf("", ""),
    val sourceSet: String? = "",
    val targetVersion: String? = "",
    val testedVersion: String? = "",
    val title: Title
)
