package com.example.gastrovote.datos

import androidx.room.Embedded

data class BarRuta(
    @Embedded val bar: Bar,
    val media: Double?,
    val resenado: Boolean
)