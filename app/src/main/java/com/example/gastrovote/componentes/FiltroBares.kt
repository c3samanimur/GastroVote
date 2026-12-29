package com.example.gastrovote.componentes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.gastrovote.R
import com.example.gastrovote.datos.Bar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltroBares(
    bares: List<Bar>,
    seleccionado: Int?,
    onSeleccionar: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    var abierto by remember { mutableStateOf(false) }
    val todos = stringResource(R.string.todos_los_bares)
    val texto = bares.firstOrNull { it.id == seleccionado }?.nombre ?: todos

    ExposedDropdownMenuBox(
        expanded = abierto,
        onExpandedChange = { abierto = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = texto,
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.filtrar_por_bar)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = abierto) },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = abierto,
            onDismissRequest = { abierto = false }
        ) {
            DropdownMenuItem(
                text = { Text(todos) },
                onClick = {
                    onSeleccionar(null)
                    abierto = false
                }
            )
            bares.forEach { bar ->
                DropdownMenuItem(
                    text = { Text(bar.nombre) },
                    onClick = {
                        onSeleccionar(bar.id)
                        abierto = false
                    }
                )
            }
        }
    }
}