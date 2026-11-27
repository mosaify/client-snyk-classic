package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable

@Serializable
public data class MaturityLevel(
    val format: String,
    val level: String,
)
