@file:Suppress("UnstableApiUsage")

plugins {
    `java-library`
    id("io.freefair.lombok") version "8.6"
    `jvm-test-suite`

    id("dev.yumi.gradle.licenser") version "1.2.+"
    `maven-publish`
    signing
}

group = "org.polyfrost"
version = "0.0.1-SNAPSHOT"
description = File("README.md").readLines().first { it.startsWith("> ") }
    .substringAfter(">").substringBefore("\n")

dependencies {
    implementation("net.sf.jopt-simple:jopt-simple:4.5")
    implementation("org.ow2.asm:asm-tree:9.7")
    implementation("org.apache.logging.log4j:log4j-api:2.17.2")
    implementation("com.github.xtrm-en:deencapsulation:42b829f37362907833386b6a878a91deb352f95e")

    runtimeOnly("org.apache.logging.log4j:log4j-core:2.17.2")
}

java {
    withSourcesJar()
//    withJavadocJar()

    toolchain {
        // Support for J6 like the original LegacyLauncher isn't a goal, but
        // may be achieved in the future.
        languageVersion.set(JavaLanguageVersion.of(8))
    }
}

val mainSet: SourceSet = sourceSets["main"]
val apiSet = sourceSets.create("api") {
    compileClasspath += mainSet.compileClasspath
    runtimeClasspath += mainSet.runtimeClasspath
}
sourceSets {
    val mock by creating {
        compileClasspath += mainSet.compileClasspath
        runtimeClasspath += mainSet.runtimeClasspath
    }
    mainSet.compileClasspath += mock.output + apiSet.output
    mainSet.runtimeClasspath += mock.output + apiSet.output
}
val legacyLauncherCompatSet = sourceSets.create("launchwrapper") {
    compileClasspath += mainSet.compileClasspath + mainSet.output
    runtimeClasspath += mainSet.runtimeClasspath + mainSet.output
}

tasks {
    val implementationManifest = mapOf(
        "Implementation-Title" to project.name,
        "Implementation-Version" to project.version,
        "Implementation-Vendor" to "Polyfrost",
    )

    named<Jar>("sourcesJar") {
        from(apiSet.allSource)
        from(legacyLauncherCompatSet.allSource)
    }

    create<Jar>("apiJar") {
        from(apiSet.output)
        archiveClassifier.set("api")

        manifest.attributes(
            mapOf(
                "Specification-Title" to "defrost-api",
                "Specification-Version" to "0",
                "Specification-Vendor" to "Polyfrost",
            ) + implementationManifest, "org/polyfrost/defrost/api/v0/"
        )
    }

    create<Jar>("launchwrapperJar") {
        from(legacyLauncherCompatSet.output)
        archiveClassifier.set("launchwrapper")

        arrayOf(
            "net/minecraft/launchwrapper/",
            "org/polyfrost/defrost/launchwrapper/"
        ).forEach {
            manifest.attributes(
                mapOf(
                    "Specification-Title" to "legacylauncher",
                    "Specification-Version" to "1",
                    "Specification-Vendor" to "Microsoft Corporation",
                ) + implementationManifest, it
            )
        }
    }

    named<Jar>("jar") {
        manifest.attributes(
            mapOf(
                "Specification-Title" to "defrost",
                "Specification-Version" to "0",
                "Specification-Vendor" to "Polyfrost",
            ) + implementationManifest
        )
    }

    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
}

artifacts {
    archives(tasks["apiJar"])
    archives(tasks["launchwrapperJar"])
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useKotlinTest()
        }
    }
}

license {
    rule(file("CODEHEADER"))
    exclude("*.xml")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            artifact(tasks["apiJar"])
            artifact(tasks["launchwrapperJar"])
        }
    }
}