pluginManagement {
    includeBuild("../build-plugin")
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
    repositories {
        mavenCentral()
    }
}

rootProject.name = "ok-marketplace-be"

include("ok-marketplace-common")
include("ok-marketplace-api-v1")
include("ok-marketplace-app")
