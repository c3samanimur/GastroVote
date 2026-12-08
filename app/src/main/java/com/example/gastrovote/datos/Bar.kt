package com.example.gastrovote.datos

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bares")
data class Bar(
    @PrimaryKey val id: Int,
    val nombre: String,
    val tapa: String,
    val descripcion: String,
    val precio: Double,
    val direccion: String,
    val telefono: String,
    val web: String,
    val favorito: Boolean = false
)