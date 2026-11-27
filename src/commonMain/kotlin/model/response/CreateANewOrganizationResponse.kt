package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class CreateANewOrganizationResponse(
    val id: String,
    val name: String,
    val slug: String,
    val url: String,
    val created: Instant,
    val group: Group,
)
