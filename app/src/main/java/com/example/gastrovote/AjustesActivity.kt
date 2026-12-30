package com.example.gastrovote

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.crearCanal
import com.example.gastrovote.componentes.guardarNombre
import com.example.gastrovote.componentes.guardarNoti
import com.example.gastrovote.componentes.leerNombre
import com.example.gastrovote.componentes.leerNoti
import com.example.gastrovote.componentes.mostrarRecordatorios
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.worker.RecordatorioWorker

class AjustesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.title_activity_ajustes),
                            onAtras = { finish() }
                        )
                    }
                ) { innerPadding ->
                    val context = LocalContext.current
                    var nombre by rememberSaveable { mutableStateOf(leerNombre(context)) }
                    var notificaciones by rememberSaveable { mutableStateOf(leerNoti(context)) }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        OutlinedTextField(
                            value = nombre,
                            onValueChange = { nombre = it },
                            label = { Text(stringResource(R.string.tu_nombre)) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(stringResource(R.string.recibir_notificaciones))
                                Switch(
                                    checked = notificaciones,
                                    onCheckedChange = { nuevoValor ->
                                        notificaciones = nuevoValor
                                        guardarNoti(context, nuevoValor)
                                    }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                guardarNombre(context, nombre.trim())
                                Toast.makeText(context,
                                    getString(R.string.nombre_cambiado), Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.guardar_nombre))
                        }

                        Button(
                            onClick = {
                                val peticion = OneTimeWorkRequestBuilder<RecordatorioWorker>().build()
                                WorkManager.getInstance(context).enqueue(peticion)
                                Toast.makeText(context,
                                    getString(R.string.probando_el_recordatorio), Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.probar_recordatorio))
                        }
                    }
                }
            }
        }
    }
}

