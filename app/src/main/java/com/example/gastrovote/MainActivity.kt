package com.example.gastrovote

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.lifecycleScope
import com.example.gastrovote.componentes.BarraSuperior
import com.example.gastrovote.componentes.Cabecera
import com.example.gastrovote.componentes.Conexion
import com.example.gastrovote.componentes.comprobarTipoConexion
import com.example.gastrovote.componentes.crearCanal
import com.example.gastrovote.componentes.leerNombre
import com.example.gastrovote.datos.GastroVoteDatabase
import com.example.gastrovote.datos.GastroVoteRepositorio
import com.example.gastrovote.datos.cargarDatosIniciales
import com.example.gastrovote.ui.theme.GastroVoteTheme
import com.example.gastrovote.vista.InicioViewModel
import com.example.gastrovote.worker.programarRecordatorio
import kotlinx.coroutines.launch
import kotlinx.serialization.descriptors.PrimitiveKind

class MainActivity : ComponentActivity() {
    private val viewModel: InicioViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        crearCanal(this)
        programarRecordatorio(this)
        lifecycleScope.launch {
            val bd = GastroVoteDatabase.getInstance(applicationContext)
            val repo = GastroVoteRepositorio(bd.gastrovoteDao())
            cargarDatosIniciales(applicationContext, repo)
        }
        setContent {
            GastroVoteTheme {
                var menuAbierto by remember { mutableStateOf(false) }
                var mostrarAcercaDe by remember { mutableStateOf(false) }

                val pedirPermiso = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { }

                LaunchedEffect(Unit) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        pedirPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = stringResource(R.string.gastrovote),
                            acciones = {
                                IconButton(onClick = { menuAbierto = true }) {
                                    Icon(
                                        Icons.Default.MoreVert,
                                        contentDescription = stringResource(R.string.mas_opciones)
                                    )
                                }
                                    DropdownMenu(
                                    expanded = menuAbierto,
                                    onDismissRequest = { menuAbierto = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.menu_ajustes)) },
                                        onClick = {
                                            menuAbierto = false
                                            startActivity(Intent(this@MainActivity, AjustesActivity::class.java))
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.menu_acerca_de)) },
                                        onClick = {
                                            menuAbierto = false
                                            mostrarAcercaDe = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.menu_compartir))  },
                                        onClick = {
                                            menuAbierto = false
                                            val enviar = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(Intent.EXTRA_TEXT, getString(R.string.texto_compartir_app))
                                            }
                                            startActivity(Intent.createChooser(enviar, null))
                                        }
                                    )
                                        DropdownMenuItem(
                                            text = { Text(stringResource(R.string.mis_resenas)) },
                                            onClick = {
                                                menuAbierto = false
                                                startActivity(Intent(this@MainActivity,
                                                    ResenadosActivity::class.java))
                                            }
                                        )

                                        DropdownMenuItem(
                                            text = { Text(stringResource(R.string.favoritos)) },
                                            onClick = {
                                                menuAbierto = false
                                                startActivity(Intent(this@MainActivity, FavoritosActivity::class.java))
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = {Text(stringResource(R.string.mis_logros))},
                                            onClick = {
                                                menuAbierto = false
                                                startActivity(Intent(this@MainActivity,
                                                    LogrosActivity::class.java))
                                            }
                                        )
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    val resenados by viewModel.resenadosActualmente.collectAsState()
                    val total by viewModel.totalResenados.collectAsState()
                    Pantalla(
                        modifier = Modifier.padding(innerPadding),
                        baresResenados = resenados,
                        totalBares = total
                    )
                }
                if (mostrarAcercaDe) {
                    AlertDialog(
                        onDismissRequest = { mostrarAcercaDe = false },
                        title = { Text(stringResource(R.string.menu_acerca_de)) },
                        text = { Text(stringResource(R.string.acerca_de)) },
                        confirmButton = {
                            TextButton(onClick = { mostrarAcercaDe = false }) {
                                Text(stringResource(R.string.aceptar))
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Pantalla(modifier: Modifier, baresResenados: Int, totalBares: Int) {
        val contexto = LocalContext.current
        var nombreUsuario by remember { mutableStateOf(leerNombre(contexto)) }

        LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
            nombreUsuario = leerNombre(contexto)
        }
        val conexion = remember { comprobarTipoConexion(contexto) }
        val hayConexion = conexion != Conexion.NINGUNA
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Cabecera()

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = if (nombreUsuario.isBlank()) stringResource(R.string.saludo_anonimo)
                    else stringResource(R.string.saludo_nombre, nombreUsuario),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.ruta_progreso, baresResenados, totalBares),
                    fontWeight = FontWeight.ExtraBold
                )
                LinearProgressIndicator(
                    progress = { if (totalBares > 0) baresResenados.toFloat() / totalBares else 0f },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        contexto.startActivity(Intent(contexto, RutaActivity::class.java))
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(stringResource(R.string.ver_la_ruta))
                }

                Text(
                    when(conexion){
                        Conexion.WIFI -> stringResource(R.string.conectado_por_wifi)
                        Conexion.DATOS -> stringResource(R.string.conectado_por_datos)
                        Conexion.NINGUNA -> stringResource(R.string.sin_conexion)
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

}