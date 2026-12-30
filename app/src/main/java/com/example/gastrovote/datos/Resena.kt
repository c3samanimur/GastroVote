package com.example.gastrovote.datos

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "resenas",
    foreignKeys = [
    ForeignKey(
        entity = Bar::class,
        parentColumns = ["id"],
        childColumns = ["barId"],
        onDelete = ForeignKey.CASCADE
    )
    ],
    indices = [Index("barId")]
)
data class Resena(
    @PrimaryKey(autoGenerate = true ) val id: Long = 0,
    val barId: Int,
    val fecha: Long,
    val tamano: String,
    val precioFinal: Double,
    val puntuacion: Int,
    val calidadPrecio: Int,
    val etiquetas: String,
    val meGusta: Boolean = false,
    val comentario: String
)