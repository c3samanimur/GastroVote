package com.example.gastrovote.datos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GastroVoteDAO {

    @Query("SELECT * FROM bares ORDER BY id")
    fun obtenerBares(): Flow<List<Bar>>


    @Query("SELECT * FROM bares WHERE favorito = 1 ORDER BY id")
    fun obtenerBaresFavoritos(): Flow<List<Bar>>

    @Transaction
    @Query("SELECT * FROM bares WHERE id = :barId")
    fun obtenerBarConResenas(barId: Int): Flow<BarConResenas?>

    @Query("UPDATE bares SET favorito = :favorito WHERE id = :barId")
    suspend fun actualizarFavorito(favorito: Boolean, barId: Int)

    @Insert
    suspend fun insertarResena(resena: Resena)

    @Update
    suspend fun actualizarResena(resena: Resena)

    @Delete
    suspend fun eliminarResena(resena: Resena)

    @Query("SELECT * FROM resenas ORDER BY fecha DESC")
    fun obtenerResenas(): Flow<List<Resena>>


    @Query("SELECT * FROM resenas WHERE barId = :barId ORDER BY fecha DESC")
    fun obtenerResenasBar(barId: Int): Flow<List<Resena>>

    @Query("SELECT avg(puntuacion) from resenas WHERE barId = :barId")
    fun obtenerPuntuacionMedia(barId: Int): Flow<Double?>

    @Query("SELECT count(distinct barId) FROM resenas")
    fun obtenerNumBaresResenados(): Flow<Int>



}