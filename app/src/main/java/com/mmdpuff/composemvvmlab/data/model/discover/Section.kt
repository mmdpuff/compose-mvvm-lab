package com.mmdpuff.composemvvmlab.data.model.discover

data class Section(
    val action: Action,
    val id: String,
    val libraryIds: List<String>,
    val limit: Int,
    val style: String,
    val subtitle: Subtitle,
    val title: Title,
    val type: String
)
