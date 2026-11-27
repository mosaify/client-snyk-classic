@file:Suppress("UnstableApiUsage")

rootProject.name = "client-snyk-classic"

if (gradle.parent == null) includeBuild("../util-platform-classic")

pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }

    plugins {
        id("org.gradle.toolchains.foojay-resolver-convention") version
                providers.gradleProperty("versionOfToolchainsFoojayResolver").get()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention")
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        mavenCentral()
    }
    versionCatalogs {
        create("ktor_libs")
            .from("io.ktor:ktor-version-catalog:${providers.gradleProperty("versionOfKtor").get()}")
    }
}
