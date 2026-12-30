package com.example.gastrovote.datos

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "logros")
data class Logro(
    @PrimaryKey val id: Int,
    val nombre: String,
    val descripcion: String,
    val conseguido: Boolean = false,
    val fecha: Long? = null
)