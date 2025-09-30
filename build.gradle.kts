plugins {
    kotlin("jvm") version "1.9.23"

    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(kotlin("test"))


    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
}


application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}