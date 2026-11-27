package dev.mosaify.client.snyk.model.request

import kotlinx.serialization.Serializable

@Serializable
public data class AggregatedIssuesRequest(
    val includeDescription: Boolean? = null,
    val includeIntroducedThrough: Boolean? = null,
    val filters: Filters? = null,
)
