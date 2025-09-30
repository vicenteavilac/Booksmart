package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Archivo: Main.kt

import kotlinx.coroutines.runBlocking
import kotlin.system.exitProcess

fun main() = runBlocking {
    // 1. Mostrar catálogo de libros
    mostrarCatalogo()

    // IL1.1 - Aplicación de Lógica y Fundamentos Básicos
    // IL1.3 - Manejo de errores con try-catch para datos inválidos
    try {
        // 2. Seleccionar libros para préstamo
        print("\nSeleccione libros para préstamo (números separados por coma): ")
        val seleccionInput = readLine()
        val indicesSeleccionados = seleccionInput
            ?.split(",")
            ?.mapNotNull { it.trim().toIntOrNull() }

        if (indicesSeleccionados.isNullOrEmpty()) {
            println("❌ Error: Selección inválida. Por favor, intente de nuevo.")
            return@runBlocking
        }

        val librosSeleccionados = indicesSeleccionados.map { index ->
            catalogo.getOrNull(index - 1)
        }.filterNotNull()

        if (librosSeleccionados.isEmpty()) {
            println("❌ Error: Los libros seleccionados no son válidos.")
            return@runBlocking
        }

        print("Tipo de usuario (estudiante/docente/externo): ")
        val tipoUsuario = readLine() ?: "externo"

        // 3. Calcular valores
        // IL1.2 - Uso de funciones de orden superior (sumOf) para análisis de colecciones
        val subtotal = librosSeleccionados.sumOf { it.costoFinal() }
        val descuento = calcularDescuento(tipoUsuario, subtotal)
        val multa = calcularMulta(0) // Días de retraso para el ejemplo

        // 4. Simular entrega de forma asíncrona
        val estado = procesarPrestamoAsync(librosSeleccionados, tipoUsuario)

        // IL1.3 - Manejo de estados con sealed class y una expresión 'when'
        when (estado) {
            is EstadoPrestamo.EnPrestamo -> {
                // 5. Mostrar resumen final
                println("\n=== RESUMEN DEL PRÉSTAMO ===")
                librosSeleccionados.forEach { libro ->
                    println("- ${libro.descripcion().replace("Precio: ", "")}")
                }
                println("\nSubtotal: $$subtotal")
                println("Descuento $tipoUsuario (${(descuento / subtotal * 100).toInt()}%): -$$descuento")
                println("Multa por retraso: $$multa (sin retraso)")
                val total = subtotal - descuento + multa
                println("\nTOTAL: $$total")
                println("\nEstado final: En Préstamo")
                println("Tiempo estimado para retiro/activacion digital: 3 s")

                // IL1.2 - Uso de funciones de orden superior para reportes
                val librosFisicos = librosSeleccionados.filterIsInstance<LibroFisico>()
                val librosDigitales = librosSeleccionados.filterIsInstance<LibroDigital>()

                println("\n--- Reporte de Préstamos ---")
                println("Libros Físicos: ${librosFisicos.size}")
                println("Libros Digitales: ${librosDigitales.size}")
            }
            is EstadoPrestamo.Error -> {
                println("❌ Error en el préstamo: ${estado.msg}")
            }
            else -> {
                println("Estado inesperado del préstamo.")
            }
        }
    } catch (e: Exception) {
        // IL1.3 - Captura de cualquier excepción general
        println("❌ Ha ocurrido un error inesperado: ${e.message}")
    }
}