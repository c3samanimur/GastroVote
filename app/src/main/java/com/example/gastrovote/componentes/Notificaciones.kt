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
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import com.example.gastrovote.DetalleBarActivity
import com.example.gastrovote.MainActivity
import com.example.gastrovote.RutaActivity

fun crearCanal(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val canal = NotificationChannel(
            Claves.CANAL_RESENAS,
            context.getString(R.string.canal_nombre),
            NotificationManager.IMPORTANCE_DEFAULT
        )
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(canal)

        val recordatorios = NotificationChannel(
            Claves.CANAL_RECORDATORIOS,
            context.getString(R.string.canal_recordatorios_nombre),
            NotificationManager.IMPORTANCE_DEFAULT
        )
        manager.createNotificationChannel(recordatorios)
    }
}

fun mostrarNotificacion(context: Context, id: Int, texto: String, indiceBar: Int) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
        != PackageManager.PERMISSION_GRANTED
    ) {
        return
    }

    val intent = Intent(context, DetalleBarActivity::class.java).apply {
        putExtra(Claves.EXTRA_INDICE_BAR, indiceBar)
    }
    val pendingIntent = PendingIntent.getActivity(
        context, id, intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val notificacion = NotificationCompat.Builder(context, Claves.CANAL_RESENAS)
        .setSmallIcon(R.drawable.outline_restaurant_24)
        .setContentTitle(context.getString(R.string.gastrovote))
        .setContentText(texto)
        .setContentIntent(pendingIntent)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(id, notificacion)
}

fun mostrarRecordatorios(context: Context, sinResenar: Int){
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
        != PackageManager.PERMISSION_GRANTED
    ) {
        return
    }
    val intent = Intent(context, RutaActivity::class.java)
    val pendingIntent = PendingIntent.getActivity(
        context, Claves.ID_NOTIFICACION_RESULTADO, intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val notificacion = NotificationCompat.Builder(context, Claves.CANAL_RECORDATORIOS)
        .setSmallIcon(R.drawable.outline_restaurant_24)
        .setContentTitle(context.getString(R.string.gastrovote))
        .setContentText(context.getString(R.string.recordatorio_texto, sinResenar))
        .setContentIntent(pendingIntent)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(Claves.ID_NOTIFICACION_RESULTADO, notificacion)
}