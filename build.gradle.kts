plugins {
    kotlin("jvm") version "1.9.23"
    // 1. **ERROR CORREGIDO**: Se agrega el plugin 'application' aquí
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // 2. **ERROR CORREGIDO**: Se consolidan todas las dependencias en un solo bloque.
    testImplementation(kotlin("test"))

    // Dependencia OBLIGATORIA para Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
}

// 3. **ERROR CORREGIDO**: Sintaxis correcta para configurar la clase principal.
application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}