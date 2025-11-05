pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

rootProject.name = "ok-mp-202408"

includeBuild("build-plugin")
includeBuild("lessons")
includeBuild("ok-marketplace-be")