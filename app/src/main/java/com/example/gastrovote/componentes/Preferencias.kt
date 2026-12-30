package com.example.gastrovote.componentes

import android.content.Context
import androidx.core.content.edit
import com.example.gastrovote.Claves

private fun prefs(context: Context) =
    context.getSharedPreferences(Claves.PREFS_FICHERO, Context.MODE_PRIVATE)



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