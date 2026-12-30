@file:Suppress("UnstableApiUsage")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven("https://libraries.minecraft.net/")
        maven("https://jitpack.io") {
            content {
                includeGroup("com.github.xtrm-en")
            }
        }
    }
}

rootProject.name = "defrost"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.+"
}