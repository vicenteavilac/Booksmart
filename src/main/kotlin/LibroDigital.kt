package org.example

// Clase hija que hereda de Libro
class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Double,
    diasPrestamo: Int,
    val drm: Boolean // Propiedad de libros digitales
) : Libro(titulo, autor, precioBase, diasPrestamo) {

    // Sobreescrituradel metodo para polimorfismo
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