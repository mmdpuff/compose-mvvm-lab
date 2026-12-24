package com.mmdpuff.composemvvmlab.data.model.details

data class Example(
    val code: String,
    val id: String,
    val language: String,
    val requiredArtifactIds: List<String>,
    val sourceSet: String,
    val targetVersion: String,
    val testedVersion: Any,
    val title: Title
)
