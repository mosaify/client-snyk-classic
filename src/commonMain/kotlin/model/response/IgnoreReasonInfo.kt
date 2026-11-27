package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class IgnoreReasonInfo(
    val path: Collection<String>,
    val source: String,
    override val reason: String,
    override val created: Instant,
    override val ignoredBy: IgnoredBy,
    override val reasonType: String,
    override val disregardIfFixable: Boolean,
    override val expires: Instant? = null,
) : IgnoreReason
