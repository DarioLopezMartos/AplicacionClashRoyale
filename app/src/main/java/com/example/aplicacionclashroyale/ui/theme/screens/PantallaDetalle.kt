
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.ui.theme.AzulOscuro
import com.example.aplicacionclashroyale.ui.theme.themes.AplicacionClashRoyaleTheme

@Composable
fun PantallaDetalle(
    carta: Carta,
    editarCarta: () -> Unit,
    eliminarCarta: () -> Unit,
    editable: Boolean = true
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = carta.nombre,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = AzulOscuro
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            ImagenCarta(carta.nombre)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Rareza: ${carta.rareza}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = AzulOscuro
                )

                Text(
                    text = "Coste de elixir: ${carta.elixir}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = AzulOscuro
                )

                Text(
                    text = "Descripción",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = carta.descripcion,
                    fontSize = 16.sp,
                    color = AzulOscuro
                )
            }
        }

        if (editable) {
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = editarCarta,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Editar carta")
            }

            Button(
                onClick = eliminarCarta,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                ),
                modifier = Modifier.fillMaxWidth()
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
