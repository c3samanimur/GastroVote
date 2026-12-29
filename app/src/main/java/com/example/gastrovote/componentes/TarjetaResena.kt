package com.example.gastrovote.componentes

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovote.R
import com.example.gastrovote.datos.ResenaConBar
import java.text.DateFormat
import java.util.Date

@Composable
fun TarjetaResena(
    item: ResenaConBar,
    onEditar: () -> Unit,
    onBorrar: () -> Unit
) {
    var menuAbierto by remember { mutableStateOf(false) }
    val fecha = DateFormat.getDateInstance(DateFormat.FULL).format(Date(item.resena.fecha))

    Box {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(
                    onClick = {},
                    onLongClick = { menuAbierto = true }
                )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(item.nombreBar, style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.resena_fecha_puntuacion, fecha, item.resena.puntuacion))
                if (item.resena.comentario.isNotBlank()) {
                    Text(item.resena.comentario, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        DropdownMenu(
            expanded = menuAbierto,
            onDismissRequest = { menuAbierto = false }
        ) {

            DropdownMenuItem(
                text = { Text(stringResource(R.string.editar)) },
                onClick = {
                    menuAbierto = false
                    onEditar()
                }
            )

            DropdownMenuItem(
                text = { Text(stringResource(R.string.borrar)) },
                onClick = {
                    menuAbierto = false
                    onBorrar()
                }
            )
        }
    }
}