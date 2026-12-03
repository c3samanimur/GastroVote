package com.example.gastrovote.modelo

import java.io.Serializable

data class ReseñaPublicada(
    val nombreBar: String,
    val nombreTapa: String,
    val precioBase: Double,
    val tamaño: String,
    val puntuacion: Int,
    val calidadPrecio: Int,
    val vegetariana: Boolean,
    val sinGluten: Boolean,
    val picante: Boolean,
    val meGusta: Boolean,
    val descuento: Boolean,
    val comentario: String,
    val precioFinal: Double
) : Serializable