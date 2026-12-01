package com.example.twodo.ui.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.twodo.R
import com.example.twodo.ui.theme.TwoDoTheme

data class FilaProductoData(
    val id: Int,
    val nombre: String,
    val cantidad: String,
    val comprado: Boolean,
    val imagen: Int = R.drawable.ic_launcher_background
)

@Composable
fun FilaProducto(
    data: FilaProductoData,
    onMarcar: () -> Unit,
    onPulsar: () -> Unit,
    onBorrar: () -> Unit,
    onEditar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onPulsar() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = data.comprado,
            onCheckedChange = { onMarcar() }
        )
        Image(
            painter = painterResource(data.imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
        )
        Spacer(Modifier.width(12.dp))
        Text(data.nombre, modifier = Modifier.weight(1f))
        Text(data.cantidad, color = MaterialTheme.colorScheme.onSurfaceVariant)

        var menuAbierto by remember { mutableStateOf(false) }
        Box {
            IconButton(
                onClick = { menuAbierto = true }
            ) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = stringResource(R.string.muestrario_mas_opciones)
                )
            }
            DropdownMenu(
                expanded = menuAbierto,
                onDismissRequest = { menuAbierto = false }
            ) {
                DropdownMenuItem(
                    text = {Text(stringResource(R.string.detalle_editar))},
                    onClick = {
                        menuAbierto = false
                        onEditar()
                    }
                )
                DropdownMenuItem(
                    text= {Text(stringResource(R.string.borrar_producto))},
                    onClick = {
                        menuAbierto=false
                        onBorrar()
                    }
                )

            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun FilaProductoPreview() {
    TwoDoTheme {
        FilaProducto(
            data = FilaProductoData(
                id = 1,
                nombre = "Leche",
                cantidad = "x2",
                comprado = true
            ),
            onMarcar = { },
            onPulsar = { },
            onBorrar = { },
            onEditar = { }
        )
    }
}