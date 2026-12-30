dependencies {
    api(project(":runtime"))
}

tasks.jar {
    manifest.attributes(mapOf(
        "Specification-Version" to "1.0",
        "Specification-Title" to "interlace-gameprovider",
        "Specification-Vendor" to "org.polyfrost",

        "Implementation-Version" to project.version,
        "Implementation-Title" to "interlace",
        "Implementation-Vendor" to "Polyfrost"
    ), "org/polyfrost/interlace/game/")
}
