package com.example.uinavegacion.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.uinavegacion.ui.components.AppDrawer
import com.example.uinavegacion.ui.components.AppTopBar
import com.example.uinavegacion.ui.components.defaultDrawerItems
import com.example.uinavegacion.ui.screen.HomeScreen
import kotlinx.coroutines.launch
import androidx.navigation.compose.composable

@Composable
fun AppNavGrap(
    navController: NavHostController //libreria para manipular navegacion ( controlar navegacion)
){
    //maneja el estado del drawer ( menu lateral desplegable)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    //uso de corutina para manipular el cierre/apertura de drawer
    val scope = rememberCoroutineScope()

    //Helpers de navegaciones (para poder reutilizarlos)
    val goHome: () -> Unit = { navController.navigate(Route.Home.path)} //ir al home
    val goRegister: () -> Unit = { navController.navigate(Route.Register.path)} //ir al Register
    val goLogin: () -> Unit = { navController.navigate(Route.Login.path)} //ir al Login

    //contenedor principal para nuestro menu lateral
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { //contenido del menu
            AppDrawer(
                currentRouter = null, //llamados al component AppDrawer)
                items = defaultDrawerItems(
                    onHome = {
                        scope.launch { drawerState.close() } //cierra el menu lateral
                        goHome() // helper de redireccion
                    },
                    onLogin = {
                        scope.launch { drawerState.close() } //cierra menu lateral
                        goLogin() //helper de redireccion
                    },
                    onRegister = {
                        scope.launch { drawerState.close() } //cierra el menu lateral
                        goRegister() //helper de redireccion
                    }
                )
            )
        }
    ) {
        //dibujamos la ubicacion del topbar y las screen de mi app
        Scaffold( //contenedor que me permite crear topBar
            topBar = { //barra de navegacion superior
                AppTopBar(
                    onOpenDrawer = { scope.launch { drawerState.open()} }, //abre el drawer
                    onHome = goHome,
                    onRegister = goRegister,
                    onLogin = goLogin
                )
            }

        ) { innerPadding -> //padding para evitar solapar contenidos
            //construir el contenedor para mostrar los destinos de las navegacion
            NavHost(
                navController = navController, // controlador de navegacion
                startDestination = Route.Home.path, //Primera pagina a mostrar al inicio de la app
                modifier = Modifier.padding(innerPadding) //respeta el espacio del topbar
            ){
                //screen aceptadas para dibujar
                composable(Route.Home.path){
                    HomeScreen(
                        onGoLogin = goLogin,
                        onGoRegister = goRegister
                    )
                }
                //screen aceptadas para dibujar
                composable(Route.Login.path){
                    HomeScreen(
                        onGoLogin = goLogin,
                        onGoRegister = goRegister
                    )
                }
                //screen aceptadas para dibujar
                composable(Route.Register.path){
                    HomeScreen(
                        onGoRegister = goRegister,
                        onGoLogin = goLogin
                    )
                }


            }

        }
    }

}