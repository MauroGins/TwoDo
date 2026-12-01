package com.example.twodo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.twodo.ui.pages.PaginaDetalleProducto
import com.example.twodo.ui.pages.PaginaFormularioProducto
import com.example.twodo.ui.pages.PaginaInicio
import com.example.twodo.ui.pages.PaginaListaCompra
import com.example.twodo.ui.pages.PaginaMuestrario
import kotlinx.serialization.Serializable

//Rutas

@Serializable
object Inicio

@Serializable
object ListaCompra

@Serializable
data class DetalleProducto(val idProducto: Int)

@Serializable
object FormularioProducto

@Serializable
data class EditarProducto(val idProducto: Int)

@Serializable
object Muestrario

//Mapeo de navegacion

@Composable
fun TwoDoNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Inicio,
        modifier = modifier
    ) {
        //Destino 0
        composable<Inicio> {
            PaginaInicio()
        }
        //Destino 1 la lista
        composable<ListaCompra> {
            PaginaListaCompra(
                onProductoPulsado = { id ->
                    navController.navigate(DetalleProducto(id))
                },
                onEditarProducto = { id ->
                    navController.navigate(EditarProducto(id))
                }
            )
        }
        //Destino 2 el detalle
        composable<DetalleProducto> { entrada ->
            val ruta = entrada.toRoute<DetalleProducto>()
            PaginaDetalleProducto(
                idProducto = ruta.idProducto,
                onEditar = { navController.navigate(EditarProducto(ruta.idProducto)) }
            )
        }

        //Destino 3 el formulario
        composable<FormularioProducto> {
            PaginaFormularioProducto(
                onGuardado = { navController.navigateUp() }
            )
        }
        //Destino 4 muestrario
        composable<Muestrario> {
            PaginaMuestrario()
        }
        //Destino 5 Editar producto
        composable<EditarProducto> { entrada ->
            val ruta = entrada.toRoute<EditarProducto>()
            PaginaFormularioProducto(
                idProducto = ruta.idProducto,
                onGuardado = { navController.navigateUp() }
            )
        }

    }
}