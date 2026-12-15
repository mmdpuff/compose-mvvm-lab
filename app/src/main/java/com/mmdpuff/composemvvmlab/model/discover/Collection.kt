package com.mmdpuff.composemvvmlab.model.discover

data class Collection(
    val icon: String,
    val id: String,
    val libraryIds: List<String>,
    val title: Title
)