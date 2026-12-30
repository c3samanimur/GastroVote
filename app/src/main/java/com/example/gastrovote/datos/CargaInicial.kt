package com.example.gastrovote.datos

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

fun leerBaresJson(context: Context): List<Bar> {
    val texto = context.assets.open("bares.json")
        .bufferedReader()
        .use { it.readText() }

    val array = JSONArray(texto)
    val bares = mutableListOf<Bar>()

    for (i in 0 until array.length()) {
        val obj = array.getJSONObject(i)
        bares.add(
            Bar(
                id = obj.getInt("id"),
                nombre = obj.getString("nombre"),
                tapa = obj.getString("tapa"),
                descripcion = obj.getString("descripcion"),
                precio = obj.getDouble("precio"),
                direccion = obj.getString("direccion"),
                telefono = obj.getString("telefono"),
                web = obj.getString("web")
            )
        )
    }
    return bares
}

val logrosIniciales = listOf(
    Logro(id = 1, nombre = "Primer bocado", descripcion = "Publica tu primera reseña"),
    Logro(id = 2, nombre = "Crítico gastronómico", descripcion = "Reseña 3 bares distintos"),
    Logro(id = 3, nombre = "Corazón tapero", descripcion = "Marca 3 bares como favoritos"),
    Logro(id = 4, nombre = "Ruta completada", descripcion = "Reseña los 8 bares")
)


suspend fun cargarDatosIniciales(context: Context, repo: GastroVoteRepositorio) {
    if (repo.contarBares() == 0) {
        val bares = withContext(Dispatchers.IO) { leerBaresJson(context) }
        repo.insertarBares(bares)
        repo.insertarLogros(logrosIniciales)
    }
}