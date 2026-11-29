package com.example.gastrovote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class DetalleBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val indice = intent.getIntExtra(Claves.EXTRA_INDICE_BAR, 0)
        setContent {
            GastroVoteTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {BarraSuperior(titulo = stringResource(R.string.titulo_ficha), onAtras = {finish()})}
                ) { innerPadding ->
                    val nombre = stringArrayResource(R.array.nombres_bares)[indice]
                    val tapa = stringArrayResource(R.array.tapas_bares)[indice]
                    val descripcion = stringArrayResource(R.array.descripciones_tapas)[indice]
                    val precio = stringArrayResource(R.array.precios_tapas)[indice].toDoubleOrNull() ?: 0.0
                    val puntuacion = stringArrayResource(R.array.puntuacionesEstrella)[indice].toIntOrNull() ?: 0
                    val direccion = stringArrayResource(R.array.direcciones_bares)[indice]
                    val telefono = stringArrayResource(R.array.telefonos_bares)[indice]
                    var esFavorito by remember { mutableStateOf(false) }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        FichaBar(
                            tapaBar = tapa,
                            descripcionTapa = descripcion,
                            precioTapa = precio,
                            puntuacion = puntuacion,
                            esFav = esFavorito,
                            onAlternarFav = { esFavorito = !esFavorito }
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = direccion + " - " + telefono,
                                fontSize = 8.sp
                            )

                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {},
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.llamar).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                                FilledTonalButton(
                                    onClick = {},
                                    modifier = Modifier.weight(1f).fillMaxHeight()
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
                                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {},
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                ) {
                                    Text(
                                        text = stringResource(R.string.c_mo_llegar).uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                }
                                FilledTonalButton(
                                    onClick = {},
                                    modifier = Modifier.weight(1f).fillMaxHeight()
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
                                color = Color.Red
                            )

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .border(
                                        width = 1.5.dp,
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = RoundedCornerShape(16.dp)
                                    ),
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                            ) {
                                Column(

                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {

                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {

                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }


}

