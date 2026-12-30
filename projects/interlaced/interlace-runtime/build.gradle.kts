sourceSets {
    val main by getting
    val dummy by creating {
        compileClasspath += main.compileClasspath
        runtimeClasspath += main.runtimeClasspath
    }
    main.compileClasspath += dummy.output
    main.runtimeClasspath += dummy.output
}

dependencies {
    implementation("com.google.guava:guava:30.1-jre")
    implementation("com.google.code.gson:gson:2.8.8")
    implementation("org.apache.logging.log4j:log4j-api:2.14.1")
}
tasks.jar {
    manifest.attributes(mapOf(
        "Specification-Version" to "1.0",
        "Specification-Title" to "interlace-runtime",
        "Specification-Vendor" to "org.polyfrost",

        "Implementation-Version" to project.version,
        "Implementation-Title" to "interlace",
        "Implementation-Vendor" to "Polyfrost"
    ), "org/polyfrost/interlace/runtime/")
}
