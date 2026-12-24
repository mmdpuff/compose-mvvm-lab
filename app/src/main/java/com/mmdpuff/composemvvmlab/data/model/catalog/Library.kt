package com.mmdpuff.composemvvmlab.data.model.catalog

import kotlinx.serialization.Serializable

@Serializable
data class Library(
    val categoryIds: List<String> = emptyList(),
    val detailPath: String = "",
    val detailRevision: String = "",
    val iconUrl: String = "",
    val id: String = "",
    val isDeprecated: Boolean = false,
    val isOfficial: Boolean = false,
    val latestStableVersion: String = "",
    val license: String = "",
    val metadataUpdatedAt: String = "",
    val name: String = "",
    val platforms: List<String> = emptyList(),
    val publisher: String = "",
    val repositoryUrl: String = "",
    val searchKeywords: List<String> = emptyList(),
    val stars: Int = 0,
    val summary: Summary? = null,
    val tags: List<String> = emptyList(),
    val updatedAt: String = ""
)
