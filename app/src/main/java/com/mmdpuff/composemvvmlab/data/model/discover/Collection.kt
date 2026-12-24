package com.mmdpuff.composemvvmlab.data.model.discover

data class Collection(
    val icon: String,
    val id: String,
    val libraryIds: List<String>,
    val title: Title
)
