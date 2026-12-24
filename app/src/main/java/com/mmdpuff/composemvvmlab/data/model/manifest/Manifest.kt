package com.mmdpuff.composemvvmlab.data.model.manifest

import kotlinx.serialization.Serializable


@Serializable
data class Manifest(
    val appUpdateUrl: String,
    val appVersion: String,
    val appVersionCode: Int,
    val dataVersion: String,
    val defaultLanguage: String,
    val files: Files,
    val libraryCount: Int,
    val schemaVersion: Int,
    val supportedLanguages: List<String>,
    val updatedAt: String
)
