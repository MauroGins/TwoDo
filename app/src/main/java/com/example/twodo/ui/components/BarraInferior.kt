package com.example.twodo.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.example.twodo.R
import com.example.twodo.ui.navigation.Inicio
import com.example.twodo.ui.navigation.ListaCompra
import com.example.twodo.ui.navigation.Muestrario
import com.example.twodo.ui.theme.TwoDoTheme

@Composable
fun BarraInferior(
    destino: NavDestination?,
    onNavegar: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        NavigationBarItem(
            selected = destino?.hasRoute<Inicio>() == true,
            onClick = { onNavegar(Inicio) },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_inicio)) }
        )
        NavigationBarItem(
            selected = destino?.hasRoute<ListaCompra>() == true,
            onClick = { onNavegar(ListaCompra) },
            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_compra)) }
        )
        NavigationBarItem(
            selected = destino?.hasRoute<Muestrario>() == true,
            onClick = { onNavegar(Muestrario) },
            icon = { Icon(Icons.Default.Star, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_muestrario)) }

        )
    }
}

@Preview(showBackground = true)
@Composable
fun BarraInferiorPreview() {
    TwoDoTheme {
        BarraInferior(destino = null, onNavegar = { })
    }
}