pluginManagement {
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

rootProject.name = "HeartGuard"
include(
    ":app",
    ":core",
    ":core:designsystem",
    ":domain",
    ":data",
    ":feature:auth",
    ":feature:site",
    ":feature:profile",
    ":feature:account",
    ":feature:inquiry",
    ":feature:home",
    ":feature:checklist",
    ":feature:emergency",
    ":feature:notification",
    ":feature:record",
    ":feature:history",
)
