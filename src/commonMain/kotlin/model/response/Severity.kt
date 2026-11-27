package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class Severity(
    val level: SeverityLevel,
    @SerialName("modification_time") val modificationTime: Instant,
    val score: Float,
    val source: String,
    val vector: String,
    val version: String,
)
