package com.mmdpuff.composemvvmlab.data.model.details

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Details(
    val alternatives: List<Alternative>? = emptyList(),
    val examples: List<Example>,
    val id: String? = "",
    val installation: Installation,
    val links: Links,
    val name: String? = "",
    val overview: Overview,
    val previews: List<JsonElement> = emptyList(),
    val publisher: String? = "",
    val revision: String? = "",
    val schemaVersion: Int? = 0,
    val versions: List<Version>
)
