package com.example.gastrovote.datos

import androidx.room.Embedded

data class ResenaConBar(
    @Embedded val resena: Resena,
    val nombreBar: String
)