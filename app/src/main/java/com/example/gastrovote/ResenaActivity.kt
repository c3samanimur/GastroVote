package com.example.gastrovote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.DialogoLogroGastronomico
import com.example.gastrovote.componentes.TuReseña
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.ResenaViewModel

class ResenaActivity : ComponentActivity() {

    private val viewModel: ResenaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.titulo_resena),
                            onAtras = { onBackPressedDispatcher.onBackPressed() }
                        )
                    }
                ) { innerPadding ->
                    val bar by viewModel.bar.collectAsState()
                    val resena by viewModel.resena.collectAsState()
                    val logrosNuevos by viewModel.logrosNuevos.collectAsState()
                    val guardada by viewModel.guardada.collectAsState()

                    if (guardada && logrosNuevos.isEmpty()) {
                        LaunchedEffect(Unit) { finish() }
                    }
                    if (guardada && logrosNuevos.isNotEmpty()) {
                        DialogoLogroGastronomico(logros = logrosNuevos, cerrarDialogo = { finish() })
                    }

                    val barActual = bar ?: return@Scaffold

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(text = barActual.tapa + " · " + barActual.nombre)
                        TuReseña(
                            bar = barActual,
                            inicial = resena,
                            onPublicar = { viewModel.guardar(it) },
                            onDescartar = { finish() }
                        )
                    }
                }
            }
        }
    }
}