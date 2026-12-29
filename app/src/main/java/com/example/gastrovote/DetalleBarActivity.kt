package com.example.gastrovote

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.Conexion
import com.example.gastrovote.componentes.DialogoLogroGastronomico
import com.example.gastrovote.componentes.FichaBar
import com.example.gastrovote.componentes.comprobarTipoConexion
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.FichaViewModel

class DetalleBarActivity : ComponentActivity() {

    private val viewModel: FichaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.titulo_ficha),
                            onAtras = { finish() })
                    }
                ) { innerPadding ->
                    val datos by viewModel.barConResenas.collectAsState()
                    val media by viewModel.media.collectAsState()

                    val logrosNuevos by viewModel.logrosNuevos.collectAsState()
                    if (logrosNuevos.isNotEmpty()) {
                        DialogoLogroGastronomico(logros = logrosNuevos, cerrarDialogo = {
                            viewModel.cerrarLogros() })
                    }

                    val bar = datos?.bar ?: return@Scaffold
                    val resenas = datos?.resenas ?: emptyList()

                    val nombre = bar.nombre
                    val tapa = bar.tapa
                    val direccion = bar.direccion
                    val telefono = bar.telefono
                    val web = bar.web
                    val context = LocalContext.current
                    val conexion = remember { comprobarTipoConexion(context) }
                    val hayConexion = conexion != Conexion.NINGUNA

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        FichaBar(
                            tapaBar = tapa,
                            descripcionTapa = bar.descripcion,
                            precioTapa = bar.precio,
                            media = media,
                            esFav = bar.favorito,
                            onAlternarFav = { viewModel.alternarFavorito() }
                        )

                        Text(text = "$direccion - $telefono")

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                when (conexion) {
                                    Conexion.NINGUNA -> stringResource(R.string.sin_conexion)
                                    Conexion.WIFI -> stringResource(R.string.conectado_por_wifi)
                                    Conexion.DATOS -> stringResource(R.string.conectado_por_datos)
                                }
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_DIAL, "tel:$telefono".toUri())
                                        if (intent.resolveActivity(context.packageManager) != null) {
                                            context.startActivity(intent)
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.llamar).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                                FilledTonalButton(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_VIEW, web.toUri())
                                        if (intent.resolveActivity(context.packageManager) != null) {
                                            context.startActivity(intent)
                                        }
                                    },
                                    enabled = hayConexion,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.web).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val intent = Intent(
                                            Intent.ACTION_VIEW,
                                            "geo:0,0?q=${Uri.encode(direccion)}".toUri()
                                        )
                                        if (intent.resolveActivity(context.packageManager) != null) {
                                            context.startActivity(intent)
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.c_mo_llegar).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                                FilledTonalButton(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, getString(R.string.compartir_bar, tapa, nombre))
                                        }
                                        if (intent.resolveActivity(context.packageManager) != null) {
                                            context.startActivity(
                                                Intent.createChooser(intent, getString(R.string.compartir_con))
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.compartir).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        Text(
                            text = stringResource(R.string.tu_rese_a),
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        if (resenas.isEmpty()) {
                            Text(text = stringResource(R.string.aun_no_resenado))
                        }

                        resenas.forEach { r ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = 1.5.dp,
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = RoundedCornerShape(16.dp)
                                    ),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    val tamanoTexto = stringResource(
                                        when (r.tamano) {
                                            "Media" -> R.string.media
                                            "Ración" -> R.string.raci_n
                                            else -> R.string.tamano_tapa
                                        }
                                    )
                                    Text(stringResource(R.string.resena_tamano_puntuacion, tamanoTexto, r.puntuacion))
                                    Text(stringResource(R.string.resena_precio_final, r.precioFinal))
                                    if (r.comentario.isNotBlank()) {
                                        Text(r.comentario)
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = {
                                val intent = Intent(context, ResenaActivity::class.java)
                                intent.putExtra(Claves.EXTRA_BAR, bar.id)
                                startActivity(intent)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            )
                        ) {
                            Text(text = stringResource(R.string.escribir_resena))
                        }
                    }
                }
            }
        }
    }
}