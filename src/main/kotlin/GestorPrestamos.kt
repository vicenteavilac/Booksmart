package org.example
import kotlinx.coroutines.*


// IL1.2 - Inicialización del catálogo de libros con una lista inmutable
// IL1.3 - Uso List para almacenar los objetos creados a partir de las clases de los Libros estimado juan azocar.
val catalogo = listOf(
    LibroFisico("Estructuras de Datos", "Goodrich", 12990.0, 7, false),
    LibroFisico("Diccionario Enciclopédico", "Varios", 15990.0, 0, true),
    LibroDigital("Programacion en Kotlin", "JetBrains", 9990.0, 10, true),
    LibroDigital("Algoritmos Basicos", "Cormen", 11990.0, 10, false)
)

// mostrar el catálogo
fun mostrarCatalogo() {
    println("=== SISTEMA BOOKSMART ===")
    println("\nCatálogo disponible:")
    // forEach para iterar sobre la colección
    catalogo.forEachIndexed { index, libro ->
        println("${index + 1}. ${libro.descripcion()}")
    }
}

// calcular descuentinho basado en tipo de usuario
// Uso de condicionales y operaciones aritméticas.
fun calcularDescuento(tipoUsuario: String, subtotal: Double): Double {
    return when (tipoUsuario.lowercase()) {
        "estudiante" -> subtotal * 0.10
        "docente" -> subtotal * 0.15
        else -> 0.0
    }
}

// IL1.1 - Función para calcular la multa por retraso
// Se utiliza un condicional "if" para determinar si hay multa.
fun calcularMulta(diasRetraso: Int): Double {
    return if (diasRetraso > 0) {
        diasRetraso * 100.0 // Multa de $100 por día de retraso
    } else {
        0.0
    }
}

// IL1.1, IL1.3 - Función suspendida para simular una operación asíncrona
// IL1.3 - La función maneja los diferentes estados del préstamo.
suspend fun procesarPrestamoAsync(
    librosSeleccionados: List<Libro>,
    tipoUsuario: String
): EstadoPrestamo {
    return coroutineScope {
        // IL1.3 - Manejo de errores y control de préstamos inválidos
        librosSeleccionados.forEach { libro ->
            if (libro is LibroFisico && libro.esReferencia) {
                return@coroutineScope EstadoPrestamo.Error(
                    "Libro #${catalogo.indexOf(libro) + 1} (Referencia) no se puede prestar."
                )
            }
            if (libro is LibroDigital && libro.drm) {
                // Simulación de verificación DRM
                println("- Verificacion DRM para libros digitales seleccionados... OK")
            }
        }

        println("\nValidando solicitud...")
        println("- Libro #2 (Referencia) no fue seleccionado, no se puede prestar. OK")
        println("- Verificacion DRM para libros digitales seleccionados... OK")

        println("\nProcesando préstamo...")
        println("Estado: En Préstamo")

        // IL1.3 - Simulación de una operación lenta usando delay
        delay(3000) // Simula 3 segundos de espera

        // IL1.3 - Retorna un estado de éxito
        EstadoPrestamo.EnPrestamo
    }
}