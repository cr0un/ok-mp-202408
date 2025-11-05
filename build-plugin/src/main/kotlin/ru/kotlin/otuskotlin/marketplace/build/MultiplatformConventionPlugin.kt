package ru.kotlin.otuskotlin.marketplace.build

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.*
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension


class MultiplatformConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.multiplatform")

            group = rootProject.group
            version = rootProject.version

            repositories {
                mavenCentral()
            }

            extensions.configure<KotlinMultiplatformExtension> {
                jvmToolchain(21)

                jvm {
                    withJava()
                    testRuns["test"].executionTask.configure {
                        useJUnitPlatform()
                    }
                }

                sourceSets {
                    val commonMain by getting {
                        dependencies {
                            implementation(kotlin("stdlib"))
                        }
                    }

                    val commonTest by getting {
                        dependencies {
                            implementation(kotlin("test"))
                        }
                    }

                    val jvmMain by getting {
                        dependencies {
                            implementation(kotlin("stdlib-jdk8"))
                        }
                    }

                    val jvmTest by getting {
                        dependencies {
                            implementation(kotlin("test-junit5"))
                        }
                    }
                }
            }
        }
    }
}