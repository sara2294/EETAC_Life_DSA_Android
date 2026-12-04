import java.util.Properties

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

// Unity integration
val unityExportDir = file("../../UnityExport")
val unityLibraryDir = unityExportDir.resolve("unityLibrary")
val hasUnityExport = unityLibraryDir.isDirectory

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        google()
        mavenCentral()

        if (hasUnityExport) {
            flatDir {
                dirs(unityLibraryDir.resolve("libs"))
            }
        }
    }
}

rootProject.name = "EETAC Life"

include(":app")

// Register Unity as an optional external module
if (hasUnityExport) {
    include(":unityLibrary")
    project(":unityLibrary").projectDir = unityLibraryDir

    val unityProperties = Properties().apply {
        unityExportDir.resolve("gradle.properties")
            .inputStream().use { load(it) }
    }

    gradle.beforeProject {
        if (path == ":unityLibrary") {
            unityProperties.forEach { key, value ->
                extensions.extraProperties.set(key.toString(), value)
            }
        }
    }
}