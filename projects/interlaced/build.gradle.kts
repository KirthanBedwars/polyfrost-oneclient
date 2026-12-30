@file:Suppress("UnstableApiUsage")

plugins {
    id("io.freefair.lombok") version "8.6"
}

group = "org.polyfrost"
version = "0.1.0-SNAPSHOT"
description = "A Fabric Loader extension to support a subset of Legacy MinecraftForge apis."

subprojects {
    group = "${rootProject.group}.${rootProject.name}"
    version = rootProject.version

    arrayOf(
        "java-library",
        "io.freefair.lombok",
        "jvm-test-suite",
        "maven-publish", "signing"
    ).forEach { apply(plugin = it) }

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
    }

    val implementation by configurations

    dependencies {
        implementation("net.fabricmc:fabric-loader:0.15.11")
        implementation("org.ow2.asm:asm:9.7")
        implementation("org.ow2.asm:asm-tree:9.7")
    }

    configure<JavaPluginExtension> {
        withSourcesJar()

        toolchain {
            languageVersion.set(JavaLanguageVersion.of(8))
        }
    }

    configure<TestingExtension> {
        suites {
            val test by getting(JvmTestSuite::class) {
                useKotlinTest()
            }
        }
    }

    configure<PublishingExtension> {
        publications {
            // Sets up the Maven integration.
            create("mavenJava", MavenPublication::class.java) {
                from(components["java"])

                pom {
                    name.set(rootProject.name)
                    description.set(rootProject.description)
                    url.set("https://github.com/Polyfrost/interlace") // https://polyfrost.org/projects/interlace

                    licenses {
                        license {
                            name.set("ARR")
//                            url.set(it.url)
//                            distribution.set(it.distribution)
                        }
                    }

                    developers {
                        developer {
                            id.set("xtrm")
                            name.set("lily <oss@xtrm.me>")
                        }
                    }

                    scm {
                        connection.set("scm:git:git://github.com/Polyfrost/interlace.git")
                        developerConnection.set("scm:git:ssh://github.com/Polyfrost/interlace.git")
                        url.set("https://github.com/Polyfrost/interlace")
                    }
                }

                // Configure the signing extension to sign this Maven artifact.
                configure<SigningExtension> {
                    isRequired = project.properties["signing.keyId"] != null
                    sign(this@create)
                }
            }
        }
    }
}