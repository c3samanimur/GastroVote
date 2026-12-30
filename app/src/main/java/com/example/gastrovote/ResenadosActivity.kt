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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.DeslizableResena
import com.example.gastrovote.componentes.FiltroBares
import com.example.gastrovote.componentes.DeslizableResena
import com.example.gastrovote.datos.Resena
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.MisResenasViewModel
import kotlinx.coroutines.launch

class ResenadosActivity : ComponentActivity() {

    private val viewModel: MisResenasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                val snackbar = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()
                val textoBorrada = stringResource(R.string.resena_borrada)
                val textoDeshacer = stringResource(R.string.deshacer)

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(snackbar) },
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.mis_resenas),
                            onAtras = { finish() }
                        )
                    }
                ) { innerPadding ->
                    val filtro by viewModel.filtro.collectAsState()
                    val resenas by viewModel.resenas.collectAsState()
                    val bares by viewModel.bares.collectAsState()
                    var borrar by remember { mutableStateOf<Resena?>(null) }

                    val visibles = if (filtro == null) resenas else resenas.filter { it.resena.barId == filtro }

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        FiltroBares(
                            bares = bares,
                            seleccionado = filtro,
                            onSeleccionar = { viewModel.filtrar(it) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        )

                        if (visibles.isEmpty()) {
                            Text(
                                text = stringResource(R.string.sin_resenas),
                                modifier = Modifier.padding(16.dp)
                            )

                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(visibles, key = { it.resena.id }) { item ->
                                    DeslizableResena (
                                        item = item,
                                        onEditar = { editar(item.resena.id) },
                                        onBorrar = {
                                            borrar = item.resena },
                                        onDeslizar = {

                                            viewModel.borrar(item.resena)
                                            scope.launch {
                                                val resultado = snackbar.showSnackbar(
                                                    message = textoBorrada,
                                                    actionLabel = textoDeshacer,
                                                    duration = SnackbarDuration.Short
                                                )

                                                if (resultado == SnackbarResult.ActionPerformed) {
                                                    viewModel.restaurar(item.resena)}
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }

                    borrar?.let { resena ->
                        AlertDialog(
                            onDismissRequest = { borrar = null },
                            title = { Text(stringResource(R.string.desea_borrar_la_rese_a)) },
                            text = { Text(stringResource(R.string.borrar_no_se_puede_deshacer)) },
                            confirmButton = {
                                TextButton(onClick = {
                                    viewModel.borrar(resena)
                                    borrar = null
                                }) {
                                    Text(stringResource(R.string.si_borrar))
                                }
                            },
                            dismissButton = {
                                TextButton(onClick = { borrar = null }) {
                                    Text(stringResource(R.string.cancelar))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
    private fun editar(resenaId: Long) {
        val intent = Intent(this, ResenaActivity::class.java)
        intent.putExtra(Claves.EXTRA_ID_RESENA, resenaId)
        startActivity(intent)
    }
}