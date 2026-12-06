package com.example.gastrovote.componentes

import android.content.Context
import androidx.core.content.edit
import com.example.gastrovote.Claves

private fun prefs(context: Context) =
    context.getSharedPreferences(Claves.PREFS_FICHERO, Context.MODE_PRIVATE)

fun leerFavoritos(context: Context): Set<Int> {
    val guardados = prefs(context).getStringSet(Claves.PREF_FAVORITOS, emptySet())  ?: emptySet()
    return guardados.map { it.toInt() }.toSet()
}


fun cambiarFav(context: Context, indice: Int, esFav: Boolean){
    val favActuales = leerFavoritos(context)

    val favNuevos = if(esFav) favActuales + indice else favActuales - indice

    prefs(context).edit {
        putStringSet(Claves.PREF_FAVORITOS, favNuevos.map { it.toString() }.toSet())
    }
}

fun leerResenados(context: Context): Set<Int>{
    val guardados = prefs(context).getStringSet(Claves.PREF_RESENADOS, emptySet()) ?: emptySet()
    return guardados.map { it.toInt() }.toSet()
}


fun cambiarResenados(context: Context, indice: Int){
    val resenadosActuales = leerResenados(context)
    val resenadosNuevos = resenadosActuales + indice

    prefs(context).edit {
        putStringSet(Claves.PREF_RESENADOS, resenadosNuevos.map { it.toString() }.toSet())
    }
}

fun leerNombre(context: Context): String{
    val nombre = prefs(context).getString(Claves.PREF_NOMBRE, "") ?: ""
    return nombre
}

fun guardarNombre(context: Context, nombre: String){
    prefs(context).edit {
        putString(Claves.PREF_NOMBRE, nombre)
    }
}

fun leerNoti(context: Context): Boolean {
    val noti = prefs(context).getBoolean(Claves.PREF_NOTIFICACIONES, true)
    return  noti
}

fun guardarNoti(context: Context, noti: Boolean){
    prefs(context).edit{
        putBoolean(Claves.PREF_NOTIFICACIONES, noti)
    }
}