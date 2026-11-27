import dev.samoylenko.client.snyk.SnykClient
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.maps.shouldContainKey
import io.kotest.matchers.shouldBe
import io.ktor.client.call.*
import io.ktor.client.plugins.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.serialization.json.JsonObject
import kotlin.uuid.Uuid

class SnykPublicApiFreeSpec : FreeSpec({

    // Any UUID passes construction; these endpoints ignore it or reject it
    val publicClient = SnykClient(Uuid.NIL.toString())

    afterSpec { publicClient.close() }

    "without a token" - {
        "lists the client's API version" {
            publicClient.client.get("/rest/openapi").body<List<String>>() shouldContain "2025-11-05"
        }

        "serves the client's API version spec" {
            publicClient.client.get("/rest/openapi/2025-11-05").body<JsonObject>() shouldContainKey "paths"
        }

        "is unauthorized on self" {
            shouldThrow<ClientRequestException> {
                publicClient.client.get("/rest/self")
            }.response.status shouldBe HttpStatusCode.Unauthorized
        }
    }
})
