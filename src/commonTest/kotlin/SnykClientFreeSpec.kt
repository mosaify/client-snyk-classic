import dev.samoylenko.client.snyk.Extensions.isSupportedByJiraApi
import dev.samoylenko.client.snyk.SnykClient
import dev.samoylenko.client.snyk.model.request.AggregatedIssuesRequest
import io.github.oshai.kotlinlogging.KotlinLogging
import io.kotest.core.spec.style.FreeSpec
import kotlinx.coroutines.delay
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.uuid.Uuid

/**
 * # A Test Idea.
 *
 * Idea to actually test against own repos: https://snyk.io/news/snyk-launches-secure-developer-program-deepening-investment-in-open-source/
 *
 * ## Formal Ways
 *
 * 1. [TAPP](https://snyk.io/partners/tapp/ "Snyk Technology Alliance Partners")
 * 2. Or general [Partner](https://partners.snyk.io/English/ "Snyk Partner Connect")
 *
 * Option 2 offers an ongoing stream of dedicated materials including:
 *
 * - Onboarding + Implementation
 * - Sales + Technical Certification
 * - Deal Registration
 * - GTM Planning.
 *
 * ## Reasons
 *
 * 1. Free account cannot access Enterprise API.
 *
 */
class SnykClientFreeSpec : FreeSpec({

    "smokeTest".config(enabled = false, timeout = 5.minutes) {

        // Test getting orgs
        val snykOrgs = snykClient.getOrgs()
        assertTrue("Must be at least one Snyk org to test with") { snykOrgs.isNotEmpty() }

        snykOrgs.forEach {
            logger.info { "${it.id} - ${it.attributes.slug} :: ${it.attributes.name}" }
            // assertDoesNotThrow
            assertNotEquals(Uuid.NIL, Uuid.parse(it.id))
        }

        // Test getting projects
        val orgProjects = snykOrgs.take(MAX_TAKE).associateWith {
            snykClient.getOrgProjects(it.id)
                // Remove unsupported projects of unsupported types
                // FixMe: Is this backwards?!
                .filterNot { projectInfo -> projectInfo.isSupportedByJiraApi() }
        }
        // FixMe: Isn't this ALWAYS true?
        assertTrue("Must be at least one Snyk project to test with") { orgProjects.isNotEmpty() }

        orgProjects.forEach { (orgInfo, projects) ->
            projects
                .forEach { project ->
                    logger.info { "${orgInfo.id} :: ${project.id} - ${project.attributes.name}" }
                    // assertDoesNotThrow
                    assertNotEquals(Uuid.NIL, Uuid.parse(project.id))
                }
        }

        val (issueCount, _) = orgProjects.asSequence().asIterable().take(MAX_TAKE)
            .flatMap { (orgInfo, projects) -> projects.take(MAX_TAKE).map { orgInfo to it } }
            .map { (orgInfo, project) ->

                // Rate limiting
                delay(50.milliseconds)

                // Test getting an aggregated issue report
                val projectIssuesAggregated = snykClient.getProjectIssuesAggregated(
                    orgInfo.id,
                    project.id,
                    AggregatedIssuesRequest(
                        includeDescription = true,
                        includeIntroducedThrough = true
                    )
                )

                val projectJiraIssues = snykClient.getProjectJiraIssues(orgInfo.id, project.id)

                logger.info { "${project.attributes.name} :: ${projectIssuesAggregated.size} issues ::  ${projectJiraIssues.size} in JIRA" }

                projectIssuesAggregated.size to projectJiraIssues.size
            }
            .fold(0 to 0) { (issues, jira), (i, j) -> issues + i to jira + j }

        assertTrue("Must be at least one issue to test with") { issueCount > 0 }
    }
}) {

    companion object {
        private val logger = KotlinLogging.logger {}

        private const val MAX_TAKE = 5

        private val snykClient by lazy { SnykClient() }
    }
}
