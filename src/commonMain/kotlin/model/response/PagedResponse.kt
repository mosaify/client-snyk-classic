package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable

@Serializable
public data class PagedResponse(
    val jsonapi: JsonApi,
    val links: PagedResponseLinks,
    val data: Collection<ResponseDataElement>,
)
