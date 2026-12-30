blossom [![Build Status](https://img.shields.io/github/checks-status/KyoriPowered/blossom/master?label=build)](https://github.com/KyoriPowered/blossom/actions) [![Gradle Plugin](https://img.shields.io/maven-metadata/v/https/plugins.gradle.org/m2/net/kyori/blossom/maven-metadata.xml.svg?label=gradle%20plugin&style=flat)](https://plugins.gradle.org/plugin/net.kyori.blossom)
=========

# Please use Deftu's [Bloom](https://github.com/Deftu/Bloom) instead! It is better maintained.


blossom is a Gradle plugin for performing source code token replacements in Java, Kotlin, Scala, and Groovy based projects.

## Usage
Apply the plugin to your project.

```kotlin
plugins {
  id("net.kyori.blossom") version "1.3.1"
}
```

Replacements can be configured through the `BlossomExtension`.

### Global Replacement (all files)

Replacing all instances of the string `APPLE` (case-sensitive) with the string `BANANA`, in **all files**.

```kotlin
blossom {
  replaceToken("APPLE", "BANANA")
}
```

### Local Replacement (per-file)

Replacing all instances of the string `APPLE` (case-sensitive) with the string `BANANA` in the **specified file(s)**.

```kotlin
blossom {
  val constants = "src/main/java/org/example/application/Constants.java"
  replaceToken("APPLE", "BANANA", constants)
}
```
