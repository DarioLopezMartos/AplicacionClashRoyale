
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.ui.theme.AplicacionClashRoyaleTheme

@Composable
fun PantallaDetalle(
    carta: Carta,
    editarCarta: () -> Unit,
    eliminarCarta: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = carta.nombre,
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Rareza: ${carta.rareza}",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 24.dp)
            )

            Text(
                text = "Coste de elixir: ${carta.elixir}",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = carta.descripcion,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 24.dp)
            )

            Button(
                onClick = editarCarta,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp)
            ) {
                Text("Editar carta")
            }

            Button(
                onClick = eliminarCarta,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Text("Eliminar carta")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaDetalle() {
    AplicacionClashRoyaleTheme {
        PantallaDetalle(
            carta = CartaRepository.obtenerCartas()[0],
            editarCarta = {},
            eliminarCarta = {}
        )
    }
}
