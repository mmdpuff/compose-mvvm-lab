package com.mmdpuff.composemvvmlab.data.model.discover

data class Discover(
    val collections: List<Collection>,
    val dataVersion: String,
    val schemaVersion: Int,
    val sections: List<Section>
)
