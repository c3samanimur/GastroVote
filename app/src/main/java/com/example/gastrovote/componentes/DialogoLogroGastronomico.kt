package com.example.gastrovote.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.gastrovote.R
import com.example.gastrovote.datos.Logro

@Composable
fun DialogoLogroGastronomico(logros: List<Logro>, cerrarDialogo: () -> Unit) {
    AlertDialog(
        onDismissRequest = cerrarDialogo,
        icon = { Icon(Icons.Filled.EmojiEvents, contentDescription = null) },
        title = { Text(stringResource(R.string.logro_titulo)) },
        text = {
            Column {
                logros.forEach { logro ->
                    Text(stringResource(R.string.logro_texto, logro.nombre, logro.descripcion))
                }
            }
        },
        confirmButton = {
            TextButton(onClick = cerrarDialogo) {
                Text(stringResource(R.string.logro_aceptar))
            }
        }
    )
}