plugins {
    id("build-multiplatform")
}

kotlin {
    jvm {
        withJava()
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(project(":ok-marketplace-common"))
                implementation(project(":ok-marketplace-api-v1"))
                implementation(libs.coroutines.core)
            }
        }
    }
}