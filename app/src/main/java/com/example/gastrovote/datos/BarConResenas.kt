package com.example.gastrovote.datos

import androidx.room.Embedded
import androidx.room.Relation

data class BarConResenas(
    @Embedded val bar: Bar,
    @Relation(
        parentColumn = "id",
        entityColumn = "barId"
    )
    val resenas: List<Resena>
)