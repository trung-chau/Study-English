pluginManagement {
    includeBuild("build-logic/convention")

    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "BaseAndroid"
include(":app")
include(":core:common")
include(":core:datastore")
include(":core:logging")
include(":core:media")
include(":core:network")
include(":core:ui")
include(":data:local")
include(":data:remote")
include(":data:repository")
include(":domain")
include(":feature:auth")
include(":feature:home")
