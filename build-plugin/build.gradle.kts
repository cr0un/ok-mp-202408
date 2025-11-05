plugins {
    `kotlin-dsl`
}

group = "ru.kotlin.otuskotlin.marketplace.build"

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:${libs.versions.kotlin.get()}")
}

gradlePlugin {
    plugins {
        register("jvm-convention") {
            id = "build-jvm"
            implementationClass = "ru.kotlin.otuskotlin.marketplace.build.JvmConventionPlugin"
        }
        register("multiplatform-convention") {
            id = "build-multiplatform"
            implementationClass = "ru.kotlin.otuskotlin.marketplace.build.MultiplatformConventionPlugin"
        }
    }
}