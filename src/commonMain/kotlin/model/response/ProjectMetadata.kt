package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class ProjectMetadata(
    @SerialName("cli_monitored_at") val cliMonitoredAt: Instant? = null,
)
