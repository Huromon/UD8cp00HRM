// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // AGP 9.5 trae Kotlin 2.2.10 por defecto, pero las dependencias AndroidX
        // actuales están compiladas con Kotlin 2.4. Subimos el KGP para que el
        // compilador integrado de AGP pueda leer sus metadatos.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
}
