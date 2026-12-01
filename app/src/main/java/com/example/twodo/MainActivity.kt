package com.example.twodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.twodo.ui.components.BarraInferior
import com.example.twodo.ui.components.BarraSuperior
import com.example.twodo.ui.navigation.DetalleProducto
import com.example.twodo.ui.navigation.EditarProducto
import com.example.twodo.ui.navigation.FormularioProducto
import com.example.twodo.ui.navigation.Inicio
import com.example.twodo.ui.navigation.ListaCompra
import com.example.twodo.ui.navigation.Muestrario
import com.example.twodo.ui.navigation.TwoDoNavGraph
import com.example.twodo.ui.theme.TwoDoTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TwoDoTheme {
                val navController = rememberNavController()
                val entradaActual by navController.currentBackStackEntryAsState()

                val destino = entradaActual?.destination
                val enInicio = destino?.hasRoute<Inicio>() == true
                val enLista = destino?.hasRoute<ListaCompra>() == true
                val enDetalle = destino?.hasRoute<DetalleProducto>() == true
                val enFormulario = destino?.hasRoute<FormularioProducto>() == true
                val enEditar = destino?.hasRoute<EditarProducto>() == true
                val enMuestrario = destino?.hasRoute<Muestrario>() == true
                val puedeVolver = enDetalle || enFormulario || enEditar

                val titulo = when {
                    enEditar -> stringResource(R.string.titulo_editar_producto)
                    enMuestrario -> stringResource(R.string.titulo_muestrario)
                    enInicio -> stringResource(R.string.app_name)
                    enDetalle -> stringResource(R.string.titulo_detalle_producto)
                    enFormulario -> stringResource(R.string.titulo_formulario_producto)
                    else -> stringResource(R.string.titulo_lista_compra)
                }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            titulo = titulo,
                            puedeVolver = puedeVolver,
                            onVolver = { navController.navigateUp() }
                        )
                    },
                    bottomBar = {
                        if (enInicio || enLista || enMuestrario) {
                            BarraInferior(
                                destino = destino,
                                onNavegar = { ruta ->
                                    navController.navigate(ruta) {
                                        popUpTo(Inicio)
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                    },
                    floatingActionButton = {
                        if (enLista) {
                            FloatingActionButton(
                                onClick = { navController.navigate(FormularioProducto) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = stringResource(R.string.titulo_formulario_producto)
                                )
                            }
                        }
                    }) { innerPadding ->
                    TwoDoNavGraph(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


