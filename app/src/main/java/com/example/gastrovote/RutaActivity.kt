package com.example.gastrovote

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.FilaBares
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.OrdenRuta
import com.example.gastrovote.vista.RutaViewModel

class RutaActivity : ComponentActivity() {

    private val viewModel: RutaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                var menuOrden by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.titulo_ruta),
                            onAtras = { finish() },
                            acciones = {
                                IconButton(onClick = { menuOrden = true }) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.Sort,
                                        contentDescription = stringResource(R.string.ordenar)
                                    )
                                }


                                DropdownMenu(
                                    expanded = menuOrden,
                                    onDismissRequest = { menuOrden = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.orden_ruta)) },
                                        onClick = {
                                            viewModel.ordenar(OrdenRuta.RUTA)
                                            menuOrden = false
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.orden_media)) },
                                        onClick = {
                                            viewModel.ordenar(OrdenRuta.MEDIA)
                                            menuOrden = false
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.orden_precio)) },
                                        onClick = {
                                            viewModel.ordenar(OrdenRuta.PRECIO)
                                            menuOrden = false
                                        }
                                    )
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    val orden by viewModel.orden.collectAsState()


                    val texto by viewModel.texto.collectAsState()
                    val bares by remember(texto) { viewModel.buscar(texto) }.collectAsState(initial = emptyList())
                    val ordenados = when (orden) {
                        OrdenRuta.RUTA -> bares
                        OrdenRuta.MEDIA -> bares.sortedByDescending { it.media ?: 0.0 }
                        OrdenRuta.PRECIO -> bares.sortedBy { it.bar.precio }
                    }

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        OutlinedTextField(
                            value = texto,
                            onValueChange = { viewModel.cambiarTexto(it) },
                            label = { Text(stringResource(R.string.buscar_bar)) },
                            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        )

                        if (ordenados.isEmpty() && texto.isNotBlank()) {
                            Text(
                                text = stringResource(R.string.sin_resultados),
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(ordenados, key = { it.bar.id }) { barRuta ->
                                    FilaBares(
                                        nombreBar = barRuta.bar.nombre,
                                        tapa = barRuta.bar.tapa,
                                        precio = barRuta.bar.precio,
                                        media = barRuta.media,
                                        resenado = barRuta.resenado,
                                        favorito = barRuta.bar.favorito,
                                        onClick = { abrirFicha(barRuta.bar.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    private fun abrirFicha(barId: Int) {
        val intent = Intent(this, DetalleBarActivity::class.java)
        intent.putExtra(Claves.EXTRA_BAR, barId)
        startActivity(intent)
    }
}