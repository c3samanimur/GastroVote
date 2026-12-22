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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.FilaBares
import com.example.gastrovote.componentes.leerFavoritos
import com.example.gastrovote.componentes.leerResenados
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.RutaViewModel

class RutaActivity : ComponentActivity() {

    private val viewModel: RutaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.titulo_ruta),
                            onAtras = { finish() }
                        )
                    }
                ) { innerPadding ->
                    val bares by viewModel.bares.collectAsState()

                    LazyColumn(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(bares, key = { it.bar.id }) { barRuta ->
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

    private fun abrirFicha(barId: Int) {
        val intent = Intent(this, DetalleBarActivity::class.java)
        intent.putExtra(Claves.EXTRA_BAR, barId)
        startActivity(intent)
    }
}