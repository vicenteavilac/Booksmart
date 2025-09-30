package org.example

//Clase padreeee "open class" para permitir la herencia
open class Libro(
    val titulo: String,
    val autor: String,
    //IL1.3 - Uso de 'Double' como tipo de dato
    val precioBase: Double,
    //Validar que los días de préstamo sean positivos
    val diasPrestamo: Int
) {

    // IL1.3 - Metodo sobrescrito para demostrar polimorfismo.
    open fun descripcion(): String {
        return "$titulo de $autor, Precio: $$precioBase"
    }

    // Metodo puede ser sobrescrito
    open fun costoFinal(): Double {
        return precioBase
    }
}