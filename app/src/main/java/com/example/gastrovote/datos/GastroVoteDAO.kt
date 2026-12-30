package com.example.gastrovote.datos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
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

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarResena(resena: Resena)

    @Update
    suspend fun actualizarResena(resena: Resena)

    @Delete
    suspend fun eliminarResena(resena: Resena)

    @Query("SELECT * FROM resenas ORDER BY fecha DESC")
    fun obtenerResenas(): Flow<List<Resena>>

    @Query("SELECT * FROM resenas WHERE barId = :barId ORDER BY fecha DESC")
    fun obtenerResenasBar(barId: Int): Flow<List<Resena>>

    @Query("SELECT AVG(puntuacion) FROM resenas WHERE barId = :barId")
    fun obtenerPuntuacionMedia(barId: Int): Flow<Double?>

    @Query("SELECT COUNT(DISTINCT barId) FROM resenas")
    fun obtenerNumBaresResenados(): Flow<Int>

    @Query("SELECT COUNT(*) FROM bares")
    suspend fun contarBares(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarBares(bares: List<Bar>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarLogros(logros: List<Logro>)

    @Query("SELECT * FROM logros ORDER BY id")
    fun obtenerLogros(): Flow<List<Logro>>

    @Query("SELECT COUNT(*) FROM resenas")
    suspend fun numResenas(): Int

    @Query("SELECT COUNT(*) FROM bares  WHERE favorito = 1 ")
    suspend fun numFavoritos(): Int

    @Query("UPDATE logros SET conseguido = 1, fecha = :fecha WHERE id = :id AND conseguido = 0")
    suspend fun desbloquearLogro(fecha: Long, id: Int): Int

    @Query("SELECT COUNT(DISTINCT barId) FROM resenas")
    suspend fun contarBaresResenados(): Int

    @Query("SELECT * FROM resenas WHERE id = :id")
    suspend fun obtenerResena(id: Long): Resena?

    @Query("""
    SELECT bares.*,
           AVG(resenas.puntuacion) AS media,
           COUNT(resenas.id) > 0 AS resenado
    FROM bares
    LEFT JOIN resenas ON resenas.barId = bares.id
    GROUP BY bares.id
    ORDER BY bares.id
""")
    fun obtenerBaresEnRuta(): Flow<List<BarRuta>>

    @Query("SELECT * FROM bares WHERE id = :id")
    suspend fun obtenerBar(id: Int): Bar?

    @Query("""
        SELECT resenas.*, bares.nombre as nombreBar
        FROM resenas inner join bares
        on bares.id = resenas.barId
        order by resenas.fecha DESC
    """)
    fun obtenerResenasConBar(): Flow<List<ResenaConBar>>

    @Query("""
        SELECT bares.*, AVG(resenas.puntuacion) as media,
        COUNT(resenas.id) > 0 as resenado
        FROM bares
        LEFT JOIN resenas on resenas.barId = bares.id
        WHERE bares.favorito = 1
        GROUP BY bares.id
        ORDER BY bares.id
    """)
    fun obtenerFavoritos(): Flow<List<BarRuta>>

    @Query(
        """
            SELECT bares.*, AVG(resenas.puntuacion) AS media,
           COUNT(resenas.id) > 0 AS resenado
           FROM bares LEFT JOIN resenas ON
           resenas.barId = bares.id
           where bares.nombre LIKE '%' || :texto || '%' OR 
           bares.tapa LIKE '%' || :texto || '%' 
           GROUP BY bares.id
           ORDER BY bares.id
        """
    )
    fun filtrarBarNombre(texto: String): Flow<List<BarRuta>>





}