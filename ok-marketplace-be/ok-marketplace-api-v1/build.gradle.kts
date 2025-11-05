plugins {
    id("build-multiplatform")
}

kotlin {
    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(project(":ok-marketplace-common"))
                implementation(libs.coroutines.core)
            }
        }
    }
}