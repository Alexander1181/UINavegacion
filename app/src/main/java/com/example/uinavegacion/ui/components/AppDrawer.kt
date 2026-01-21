package com.example.uinavegacion.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector


//pequeña clase para estructura de las opciones menu
data class DrawerItem(
    val label: String, //Texto de l itemdel menu
    val icon: ImageVector, //Icono del item delk menu
    val onClick: () -> Unit // indicar la funcion de redireccion del menu
)

@Composable
fun AppDrawer(
    currentRouter: String?,
    items: List<DrawerItem>, //lista con items de l menu a mostrar
    modifier: Modifier = Modifier //modificadoe de diseño para el modal delm menu
){
    //crea la ventana modal poara el menu lateral desplegable
    ModalDrawerSheet(
        modifier = modifier
    ){
        //dibujar todos los items del menu
        //recordando que vienen en una lista
        items.forEach { item -> //guarda en la variable item cada elemento que consiga la lista
            NavigationDrawerItem( //muestra los item del meni de lista con diseño
                label = { Text (item.label) },
                selected = false, //identifica si el item del menu esta seleccionado de manera automatica
                onClick = item.onClick, //evento ejecuta la funcion item Menu
                icon = { Icon(item.icon, contentDescription = item.label) },
                modifier = Modifier,
                colors = NavigationDrawerItemDefaults.colors() //estilo por defecto
            )
         }
    }
}
//fincion para rellenar la lista del menu
@Composable
fun defaultDrawerItems(
    onHome: () -> Unit,
    onLogin: () -> Unit,
    onRegister: () -> Unit
): List<DrawerItem> = listOf(
    DrawerItem("Ir a la pagina principal", Icons.Filled.Home, onHome),
    DrawerItem("Ir al Inicio de sesión", Icons.Filled.AccountCircle, onLogin),
    DrawerItem("Ir al Registro", Icons.Filled.Person, onRegister)
)
