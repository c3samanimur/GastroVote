package com.example.gastrovote

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.ui.theme.GastroVoteTheme
import kotlin.text.toDoubleOrNull
import kotlin.text.toIntOrNull
import com.example.gastrovote.componentes.TuReseña

class ResenaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val indice = intent.getIntExtra(Claves.EXTRA_INDICE_BAR, 0)
        setContent {
            GastroVoteTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {BarraSuperior(titulo = stringResource(R.string.titulo_resena), onAtras = {onBackPressedDispatcher.onBackPressed()})}
                ) { innerPadding ->
                    val nombre = stringArrayResource(R.array.nombres_bares)[indice]
                    val tapa = stringArrayResource(R.array.tapas_bares)[indice]
                    val descripcion = stringArrayResource(R.array.descripciones_tapas)[indice]
                    val precio = stringArrayResource(R.array.precios_tapas)[indice].toDoubleOrNull() ?: 0.0
                    val puntuacion = stringArrayResource(R.array.puntuacionesEstrella)[indice].toIntOrNull() ?: 0
                    val direccion = stringArrayResource(R.array.direcciones_bares)[indice]
                    val telefono = stringArrayResource(R.array.telefonos_bares)[indice]
                    var esFavorito by remember { mutableStateOf(false) }
                    val context = LocalContext.current
                    Column(
                        modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp).verticalScroll(
                            rememberScrollState()
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = tapa + " . " + nombre
                            )
                        }
                        TuReseña (
                            indiceActual = indice,
                            onPublicar = { reseña ->
                                val resultado = Intent()
                                resultado.putExtra(Claves.EXTRA_RESENA, reseña)
                                setResult(Activity.RESULT_OK, resultado)
                                finish()
                            },
                            onDescartar = {finish()}
                        )
                    }
                }
            }
        }
    }
}



