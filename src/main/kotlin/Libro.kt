package org.example

// Archivo: Libro.kt

// IL1.3 - Clase base "open class" para permitir la herencia
open class Libro(
    val titulo: String,
    val autor: String,
    // IL1.3 - Uso de 'Double' como tipo de dato (IL1.1)
    val precioBase: Double,
    // IL1.1 - Validar que los días de préstamo sean positivos
    val diasPrestamo: Int
) {

    // IL1.3 - Metodo sobrescrito para demostrar polimorfismo.
    open fun descripcion(): String {
        return "$titulo de $autor, Precio: $$precioBase"
    }

    // IL1.3 - Metodo que puede ser sobrescrito (parte del polimorfismo)
    open fun costoFinal(): Double {
        return precioBase
    }
}