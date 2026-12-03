package com.example.gastrovote.componentes

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

enum class Conexion {WIFI, DATOS, NINGUNA}

fun comprobarTipoConexion(context: Context): Conexion {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val red = cm.activeNetwork ?: return Conexion.NINGUNA
    val capacidades = cm.getNetworkCapabilities(red) ?: return Conexion.NINGUNA
    return when {
        capacidades.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> Conexion.WIFI
        capacidades.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> Conexion.DATOS
        else -> Conexion.NINGUNA
    }
}