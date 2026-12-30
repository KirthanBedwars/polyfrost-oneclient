plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.+"
}

rootProject.name = "interlace"

rootDir.listFiles { it ->
    it.isDirectory && it.name.startsWith(rootProject.name + '-')
}?.forEach { module ->
    include(":${module.name}")
    project(":${module.name}").apply {
        name = module.name.substringAfter('-')
    }
}
