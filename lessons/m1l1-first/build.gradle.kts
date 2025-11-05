plugins {
    id("build-jvm")
}

dependencies {
    implementation(libs.coroutines.core)

    testImplementation(libs.junit.jupiter)
}