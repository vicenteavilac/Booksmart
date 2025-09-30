package org.example

// Archivo: LibroDigital.kt

// IL1.3 - Clase hija que hereda de Libro
class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Double,
    diasPrestamo: Int,
    val drm: Boolean // Propiedad específica de libros digitales
) : Libro(titulo, autor, precioBase, diasPrestamo) {

    // IL1.3 - Sobreescritura (override) del metodo para polimorfismo
    override fun descripcion(): String {
        return "${super.descripcion()} (Digital" +
                (if (drm) " • DRM" else "") +
                ")"
    }

    // El costo final es el precio base.
    override fun costoFinal(): Double {
        return precioBase
    }
}