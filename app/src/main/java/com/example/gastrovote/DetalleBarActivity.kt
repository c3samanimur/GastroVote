package com.example.gastrovote

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.componentes.FichaBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.IntentCompat
import androidx.core.net.toUri
import com.example.gastrovote.componentes.Conexion
import com.example.gastrovote.componentes.cambiarFav
import com.example.gastrovote.componentes.cambiarResenados
import com.example.gastrovote.componentes.comprobarTipoConexion
import com.example.gastrovote.componentes.leerFavoritos
import com.example.gastrovote.componentes.leerNoti
import com.example.gastrovote.componentes.leerResenados
import com.example.gastrovote.componentes.mostrarNotificacion
import com.example.gastrovote.modelo.ReseñaPublicada

class DetalleBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val indice = intent.getIntExtra(Claves.EXTRA_INDICE_BAR, 0)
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
                    val nombre = stringArrayResource(R.array.nombres_bares)[indice]
                    val tapa = stringArrayResource(R.array.tapas_bares)[indice]
                    val descripcion = stringArrayResource(R.array.descripciones_tapas)[indice]
                    val precio =
                        stringArrayResource(R.array.precios_tapas)[indice].toDoubleOrNull() ?: 0.0
                    val puntuacion =
                        stringArrayResource(R.array.puntuacionesEstrella)[indice].toIntOrNull() ?: 0
                    val direccion = stringArrayResource(R.array.direcciones_bares)[indice]
                    val telefono = stringArrayResource(R.array.telefonos_bares)[indice]
                    val context = LocalContext.current
                    var esFavorito by remember { mutableStateOf(indice in leerFavoritos(context)) }
                    val web = stringArrayResource(R.array.webs_bares)[indice]
                    val conexion = remember { comprobarTipoConexion(context) }
                    val hayConexion = conexion != Conexion.NINGUNA
                    var reseña by rememberSaveable {
                        mutableStateOf<ReseñaPublicada?>(null)
                    }

                    val lanzador = rememberLauncherForActivityResult(
                        ActivityResultContracts.StartActivityForResult()
                    ) { resultado ->
                        if (resultado.resultCode == Activity.RESULT_OK && resultado.data != null) {
                            reseña = IntentCompat.getSerializableExtra(
                                resultado.data!!, Claves.EXTRA_RESENA, ReseñaPublicada::class.java
                            )
                            cambiarResenados(context, indice)
                            if (leerNoti(context)) {
                                val actuales = leerResenados(context).size
                                val total = resources.getStringArray(R.array.nombres_bares).size
                                mostrarNotificacion(
                                    context, 1,
                                    getString(R.string.notif_resena_publicada, actuales, total)
                                )
                                if (actuales == total) {
                                    mostrarNotificacion(
                                        context,
                                        2,
                                        getString(R.string.notif_ruta_completada)
                                    )
                                }
                            }
                        }

                    }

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
                            descripcionTapa = descripcion,
                            precioTapa = precio,
                            puntuacion = puntuacion,
                            esFav = esFavorito,
                            onAlternarFav = {
                                esFavorito = !esFavorito
                                cambiarFav(context, indice, esFavorito)
                            }
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = direccion + " - " + telefono
                            )

                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    when (conexion) {
                                        Conexion.NINGUNA -> stringResource(R.string.sin_conexion)
                                        Conexion.WIFI -> stringResource(R.string.conectado_por_wifi)
                                        Conexion.DATOS -> stringResource(R.string.conectado_por_datos)
                                    }
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val intent =
                                            Intent(Intent.ACTION_DIAL, "tel:$telefono".toUri())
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
                                            putExtra(
                                                Intent.EXTRA_TEXT,
                                                getString(R.string.compartir_bar, tapa, nombre)
                                            )
                                        }
                                        context.startActivity(
                                            Intent.createChooser(
                                                intent,
                                                getString(
                                                    R.string.compartir_con
                                                )
                                            )
                                        )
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
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.tu_rese_a),
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .border(
                                        width = 1.5.dp,
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = RoundedCornerShape(16.dp)
                                    ),
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    var r = reseña
                                    if (r == null) {
                                        Text(
                                            text = stringResource(R.string.aun_no_resenado)
                                        )
                                    } else {
                                        val tamanoTexto = stringResource(
                                            when (r.tamaño) {
                                                "Media" -> R.string.media
                                                "Ración" -> R.string.raci_n
                                                else -> R.string.tamano_tapa
                                            }
                                        )
                                        Text(
                                            stringResource(
                                                R.string.resena_tamano_puntuacion,
                                                tamanoTexto,
                                                r.puntuacion
                                            )
                                        )
                                        Text(
                                            stringResource(
                                                R.string.resena_precio_final,
                                                r.precioFinal
                                            )
                                        )
                                    }

                                }
                            }
                            Button(
                                onClick = {
                                    val intent = Intent(context, ResenaActivity::class.java)
                                    intent.putExtra(Claves.EXTRA_INDICE_BAR, indice)
                                    lanzador.launch(intent)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.escribir_resena)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}




