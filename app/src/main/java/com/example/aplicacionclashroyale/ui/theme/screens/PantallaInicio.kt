
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplicacionclashroyale.R
import com.example.aplicacionclashroyale.ui.theme.AzulOscuro
import com.example.aplicacionclashroyale.ui.theme.themes.AplicacionClashRoyaleTheme

@Composable
fun PantallaInicio(
    verCartas: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Logo de Clash Wiki
        Image(
            painter = painterResource(id = R.drawable.logo_clash_wiki),
            contentDescription = "Logo Clash Wiki",
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Mensaje de bienvenida
        Text(
            text = "Bienvenido a Clash Wiki",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AzulOscuro,
            textAlign = TextAlign.Center
        )

        // Descripción
        Text(
            text = "Consulta la información de tus cartas favoritas.",
            fontSize = 18.sp,
            color = AzulOscuro,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 16.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Botón para consultar las cartas
        Button(
            onClick = verCartas,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = "Ver cartas",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaInicio() {
    AplicacionClashRoyaleTheme {
        PantallaInicio(verCartas = {})
    }
}
