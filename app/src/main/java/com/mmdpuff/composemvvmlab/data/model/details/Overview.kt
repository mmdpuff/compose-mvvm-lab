package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable

@Serializable
data class Overview(
    val description: Description,
    val features: List<Feature>,
    val headline: Headline
)
