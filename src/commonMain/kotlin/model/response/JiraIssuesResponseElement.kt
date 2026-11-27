package dev.mosaify.client.snyk.model.response

import kotlinx.serialization.Serializable

@Serializable
public data class JiraIssuesResponseElement(
    val jiraIssue: JiraIssueInfo
)
