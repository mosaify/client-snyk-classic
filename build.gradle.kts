import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnLockMismatchReport
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootEnvSpec

repositories {
    mavenCentral()
}

plugins {
    signing

    alias(libs.plugins.kotlin.plugin.multiplatform)
    alias(libs.plugins.kotlin.plugin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotest)

    alias(libs.plugins.maven.publish)
}

kotlin {
    jvmToolchain(providers.gradleProperty("versionOfJava").get().toInt())

    explicitApi()
    withSourcesJar(publish = true)

    js {
        nodejs {
            testTask {
                useMocha {
                    // Long API paged queries
                    timeout = "5m"
                }
            }
        }
    }

    jvm {}

    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)
    applyDefaultHierarchyTemplate {
        common {
            group("klogging") { withJvm(); withJs() }
        }
    }

    sourceSets {
        all {
            languageSettings {
                optIn("kotlin.uuid.ExperimentalUuidApi")
                optIn("kotlinx.serialization.ExperimentalSerializationApi")
            }
        }

        commonMain.dependencies {
            api(libs.kotlinx.coroutines.core)
            api(libs.kotlinx.serialization.json)

            implementation(libs.ktor.client.auth)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.serialization.kotlinx.json)

            implementation(libs.util.platform)
        }

        getByName("kloggingMain").dependencies {
            implementation(libs.klogging)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(project.dependencies.platform(libs.kotest.bom))
            implementation(libs.kotest.framework.engine)
            implementation(libs.kotest.assertions.core)
        }

        jvmMain.dependencies {
            implementation(libs.ktor.client.cio)
        }

        jvmTest.dependencies {
            implementation(project.dependencies.platform(libs.junit.bom))
            implementation(project.dependencies.platform(libs.kotest.bom))
            implementation(libs.kotest.runner.junit6)
        }

        jsMain.dependencies {
            implementation(libs.ktor.client.js)
        }
    }
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}

signing {
    useGpgCmd()
}

mavenPublishing {
    signAllPublications()

    publishToMavenCentral()

    pom {
        name = "client-snyk-classic"
        description = "A Snyk REST API Client library (Kotlin Multiplatform)"
        url = "https://github.com/mosaify/client-snyk-classic"

        licenses {
            license {
                name = "The MIT License"
                url = "https://github.com/mosaify/client-snyk-classic/blob/main/LICENSE"
            }
        }

        developers {
            developer {
                id = "samoylenko"
                name = "Michael Samoylenko"
                url = "https://github.com/samoylenko"
                roles.add("owner")
            }
        }

        contributors {
            contributor {
                name = "Vadim Kuhay"
                url = "https://github.com/rdd13r"
            }
        }

        scm {
            url = "https://github.com/mosaify/client-snyk-classic"
            connection = "scm:git:git://github.com/mosaify/client-snyk-classic.git"
            developerConnection = "scm:git:ssh://git@github.com:mosaify/client-snyk-classic.git"
        }
    }
}

rootProject.plugins.withType(YarnPlugin::class.java) {
    rootProject.the<YarnRootEnvSpec>().apply {
        ignoreScripts.set(true)
        yarnLockAutoReplace.set(true)
        yarnLockMismatchReport.set(YarnLockMismatchReport.WARNING)
    }
}
