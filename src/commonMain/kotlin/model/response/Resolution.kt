package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class Resolution(
    val details: String? = null,
    @SerialName("resolved_at") val resolvedAt: Instant,
    val type: ResolutionType,
)
