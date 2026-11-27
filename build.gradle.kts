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
    linuxX64()
    macosArm64()
    mingwX64()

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
            implementation(project.dependencies.platform(libs.kotlinx.coroutines.bom))
            api(libs.kotlinx.coroutines.core)
            implementation(project.dependencies.platform(kotlin("bom")))
            api(libs.kotlinx.serialization.json)

            implementation(ktor_libs.client.auth)
            implementation(ktor_libs.client.contentNegotiation)
            implementation(ktor_libs.client.core)
            implementation(ktor_libs.client.logging)
            implementation(ktor_libs.serialization.kotlinx.json)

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
            implementation(ktor_libs.client.cio)
        }

        jvmTest.dependencies {
            implementation(project.dependencies.platform(libs.junit.bom))
            implementation(project.dependencies.platform(libs.kotest.bom))
            implementation(libs.kotest.runner.junit6)
        }

        jsMain.dependencies {
            implementation(ktor_libs.client.js)
        }

        linuxMain.dependencies {
            implementation(ktor_libs.client.curl)
        }

        macosMain.dependencies {
            implementation(ktor_libs.client.darwin)
        }

        mingwMain.dependencies {
            implementation(ktor_libs.client.winhttp)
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
