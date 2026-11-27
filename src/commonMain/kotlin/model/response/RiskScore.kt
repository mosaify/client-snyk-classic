package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class RiskScore(
    val model: String,
    @SerialName("updated_at") val updatedAt: Instant? = null,
    val value: Int,
)
