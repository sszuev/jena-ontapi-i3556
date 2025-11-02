import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    kotlin("jvm") version "2.2.20"
    id("application")
}

group = "com.gitlab.sszuev.flashcards"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("com.gitlab.sszuev.i3556.MainKt")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.jena:jena-ontapi:5.6.0")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(24)

    compilerOptions {
        languageVersion = KotlinVersion.KOTLIN_2_2
        apiVersion = KotlinVersion.KOTLIN_2_2
        jvmTarget = JvmTarget.JVM_24
        javaParameters = true
        freeCompilerArgs.add("-Xcontext-parameters")
        freeCompilerArgs.add("-Xnested-type-aliases")
    }
}

tasks.test {
    useJUnitPlatform()
}