package com.example.gastrovote.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gastrovote.R
import com.example.gastrovote.datos.Logro
import java.text.DateFormat
import java.util.Date

@Composable
fun TarjetaLogro(logro: Logro) {
    val colorDeFondo = if (logro.conseguido) MaterialTheme.colorScheme.primaryContainer else Color.LightGray
    val colorTexto = if (logro.conseguido) MaterialTheme.colorScheme.onPrimaryContainer else Color.Gray

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorDeFondo)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = if (logro.conseguido) Icons.Filled.EmojiEvents else Icons.Filled.Lock,
                contentDescription = null,
                tint = colorTexto,
                modifier = Modifier.size(40.dp)
            )
            Text(
                text = logro.nombre,
                style = MaterialTheme.typography.titleMedium,
                color = colorTexto,
                textAlign = TextAlign.Center
            )

            Text(
                text = logro.descripcion,
                style = MaterialTheme.typography.bodySmall,
                color = colorTexto,
                textAlign = TextAlign.Center
            )

            if (logro.conseguido && logro.fecha != null) {
                val fecha = DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(logro.fecha))
                Text(
                    text = stringResource(R.string.logro_conseguido_el, fecha),
                    style = MaterialTheme.typography.labelSmall,
                    color = colorTexto
                )
            } else {
                Text(
                    text = stringResource(R.string.logro_pendiente),
                    style = MaterialTheme.typography.labelSmall,
                    color = colorTexto
                )
            }
        }
    }
}