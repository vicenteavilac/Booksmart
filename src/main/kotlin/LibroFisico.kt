package org.example

// Archivo: LibroFisico.kt

// IL1.3 - Clase hija que hereda de Libro
class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Double,
    diasPrestamo: Int,
    val esReferencia: Boolean // Propiedad específica de libros físicos
) : Libro(titulo, autor, precioBase, diasPrestamo) {

    // IL1.3 - Sobreescritura (override) del metodo para polimorfismo
    override fun descripcion(): String {
        return "${super.descripcion()} (Fisico" +
                (if (esReferencia) " • Referencia: NO SE PRESTA" else "") +
                ")"
    }

    // El costo final es el precio base, no hay lógica de precio diferente para este tipo.
    override fun costoFinal(): Double {
        return precioBase
    }
}