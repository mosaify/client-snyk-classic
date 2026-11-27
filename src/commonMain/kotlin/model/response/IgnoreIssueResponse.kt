package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class IgnoreIssueResponse(
    override val ignoredBy: IgnoredBy,
    override val reason: String,
    override val reasonType: String,
    override val created: Instant,
    override val disregardIfFixable: Boolean,
    override val expires: Instant? = null,
) : IgnoreReason
