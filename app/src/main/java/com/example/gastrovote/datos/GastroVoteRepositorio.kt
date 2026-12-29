package com.example.gastrovote.datos

import kotlinx.coroutines.flow.Flow

class GastroVoteRepositorio (private val dao : GastroVoteDAO){

    val bares: Flow<List<Bar>> = dao.obtenerBares()
    val baresFav: Flow<List<Bar>> = dao.obtenerBaresFavoritos()
    val numBaresResenados: Flow<Int> = dao.obtenerNumBaresResenados()

    fun obtenerBarConResenas(barId: Int): Flow<BarConResenas?> = dao.obtenerBarConResenas(barId)
    suspend fun actualizarFavorito(favorito: Boolean, barId: Int) = dao.actualizarFavorito(favorito, barId)
    suspend fun insertarResena(resena: Resena) = dao.insertarResena(resena)
    suspend fun actualizarResena(resena: Resena) = dao.actualizarResena(resena)
    suspend fun eliminarResena(resena: Resena) = dao.eliminarResena(resena)

    val listaResenas: Flow<List<Resena>> = dao.obtenerResenas()

    fun obtenerResenasBar(barId: Int): Flow<List<Resena>> = dao.obtenerResenasBar(barId)
    fun obtenerPuntuacionMedia(barId: Int): Flow<Double?> = dao.obtenerPuntuacionMedia(barId)

    suspend fun contarBares(): Int = dao.contarBares()
    suspend fun insertarBares(bares: List<Bar>) = dao.insertarBares(bares)
    suspend fun insertarLogros(logros: List<Logro>) = dao.insertarLogros(logros)

    val logros: Flow<List<Logro>> = dao.obtenerLogros()

    suspend fun numResenas(): Int = dao.numResenas()
    suspend fun numFavoritos(): Int = dao.numFavoritos()
    suspend fun desbloquearLogros(fecha: Long, id: Int): Int = dao.desbloquearLogro(fecha, id)
    suspend fun contarBaresResenados(): Int = dao.contarBaresResenados()
    suspend fun obtenerResena(id: Long): Resena? = dao.obtenerResena(id)

    val baresEnRuta: Flow<List<BarRuta>> = dao.obtenerBaresEnRuta()

    suspend fun obtenerBar(id: Int): Bar? = dao.obtenerBar(id)

    suspend fun guardarResena(resena: Resena) {
        if (resena.id == 0L) dao.insertarResena(resena) else dao.actualizarResena(resena)
    }

    suspend fun comprobarLogros(): List<Logro> {
        val ahora = System.currentTimeMillis()
        val resenados = dao.contarBaresResenados()
        val total = dao.contarBares()
        val cumplidos = mutableListOf<Int>()
        if (dao.numResenas() >= 1) cumplidos.add(1)
        if (resenados >= 3) cumplidos.add(2)
        if (dao.numFavoritos() >= 3) cumplidos.add(3)
        if (total > 0 && resenados >= total) cumplidos.add(4)
        val nuevos = cumplidos.filter { dao.desbloquearLogro(ahora, it) > 0 }
        return logrosIniciales.filter { it.id in nuevos }
    }

    val resenasConBar: Flow<List<ResenaConBar>> = dao.obtenerResenasConBar()
    val favoritosEnRuta: Flow<List<BarRuta>> = dao.obtenerFavoritos()

    fun filtrarBarNombre(texto: String): Flow<List<BarRuta>> = dao.filtrarBarNombre(texto)




}