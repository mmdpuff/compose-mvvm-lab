package com.mmdpuff.composemvvmlab.data.model.catalog

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val icon: String,
    val id: String,
    val name: Name,
    val order: Int
)
