package com.example.uinavegacion.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onGoLogin: () -> Unit,
    onGoRegister: () -> Unit
){
    val bg = MaterialTheme.colorScheme.surfaceVariant

    //contenedor es a pantalla completa
    Box(
        modifier = Modifier
            .fillMaxSize() //ocupa todo
            .background(bg) //color de fondo de la caja
            .padding(16.dp), //margenes interiores a la caja
        contentAlignment = Alignment.Center //centra todos sus elementos internos

    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Página Principal",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                //un espacio en blanco de tamaño determinado por mi
                Spacer(Modifier.width(8.dp))
                AssistChip(
                    onClick = {},
                    label = { Text("Botón de navegación")}
                )
            } //fin de la fila (Row)
            Spacer(Modifier.width(16.dp))

            //CARD elevado (con sombra)
            ElevatedCard(
                modifier = Modifier.fillMaxWidth() //ocupe el tamaño completo de la columna
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Soy un texto de la página principal",
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "Soy otro texto con otro formato",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            //espacio
            Spacer(Modifier.width(24.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ){
                Button(onClick = onGoLogin) { Text("Ir al inicio de sesión") }
                OutlinedButton(onClick = onGoRegister) { Text("Ir al Registro") }
            }

        }
    }

}