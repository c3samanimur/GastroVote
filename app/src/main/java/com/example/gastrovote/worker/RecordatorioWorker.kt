package com.example.gastrovote.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.gastrovote.Claves
import com.example.gastrovote.componentes.crearCanal
import com.example.gastrovote.componentes.leerNoti
import com.example.gastrovote.componentes.mostrarRecordatorios
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import java.util.concurrent.TimeUnit

class RecordatorioWorker(
    context: Context,
    params: WorkerParameters,
): CoroutineWorker(context, params) {
    override suspend fun doWork(): Result{
        val bd = GastroVoteDatabase.getInstance(applicationContext)
        val repo = GastroVoteRepositorio(bd.gastrovoteDao())

        val cuantosFaltan = repo.contarBares() - repo.contarBaresResenados()

        if (cuantosFaltan > 0 && leerNoti(applicationContext)){
            crearCanal(applicationContext)
            mostrarRecordatorios(applicationContext, cuantosFaltan)
        }

        return Result.success()
    }
}

fun programarRecordatorio(context: Context) {
    val restricciones = Constraints.Builder()
        .setRequiresBatteryNotLow(true)
        .build()

    val peticion = PeriodicWorkRequestBuilder<RecordatorioWorker>(1, TimeUnit.DAYS)
        .setConstraints(restricciones)
        .build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        "recordatorio_diario",
        ExistingPeriodicWorkPolicy.KEEP,
        peticion
    )
}