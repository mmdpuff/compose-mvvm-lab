package com.mmdpuff.composemvvmlab.data.model.details

data class Details(
    val alternatives: List<Alternative>,
    val examples: List<Example>,
    val id: String,
    val installation: Installation,
    val links: Links,
    val name: String,
    val overview: Overview,
    val previews: List<Any>,
    val publisher: String,
    val revision: String,
    val schemaVersion: Int,
    val versions: List<Version>
)
