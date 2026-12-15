package com.mmdpuff.composemvvmlab.model.catalog

data class Library(
    val categoryIds: List<String>,
    val detailPath: String,
    val detailRevision: String,
    val iconUrl: String,
    val id: String,
    val isDeprecated: Boolean,
    val isOfficial: Boolean,
    val latestStableVersion: String,
    val license: String,
    val metadataUpdatedAt: String,
    val name: String,
    val platforms: List<String>,
    val publisher: String,
    val repositoryUrl: String,
    val searchKeywords: List<String>,
    val stars: Int,
    val summary: Summary,
    val tags: List<String>,
    val updatedAt: String
)