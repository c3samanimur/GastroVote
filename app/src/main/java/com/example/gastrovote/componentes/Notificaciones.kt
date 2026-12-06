package com.example.gastrovote.componentes

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.gastrovote.Claves
import com.example.gastrovote.R
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

fun crearCanal(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val canal = NotificationChannel(
            Claves.CANAL_RESENAS,
            context.getString(R.string.canal_nombre),
            NotificationManager.IMPORTANCE_DEFAULT
        )
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(canal)
    }
}

fun mostrarNotificacion(context: Context, id: Int, texto: String) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
        != PackageManager.PERMISSION_GRANTED
    ) {
        return
    }

    val notificacion = NotificationCompat.Builder(context, Claves.CANAL_RESENAS)
        .setSmallIcon(R.drawable.outline_restaurant_24)
        .setContentTitle(context.getString(R.string.gastrovote))
        .setContentText(texto)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(id, notificacion)
}