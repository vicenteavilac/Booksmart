package org.example

// IL1.1, IL1.3 - Uso de sealed class
sealed class EstadoPrestamo {
    object Pendiente : EstadoPrestamo()
    object EnPrestamo : EstadoPrestamo()
    object Devuelto : EstadoPrestamo()
    data class Error(val msg: String) : EstadoPrestamo()
}