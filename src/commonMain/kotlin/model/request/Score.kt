package dev.mosaify.client.snyk.model.request

import kotlinx.serialization.Serializable

@Serializable
public data class Score(
    val min: Double? = null,
    val max: Double? = null,
)
