package com.mmdpuff.composemvvmlab.data.model.manifest

import kotlinx.serialization.Serializable

@Serializable

data class Files(
    val catalog: String,
    val discover: String
)
