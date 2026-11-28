
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aplicacionclashroyale.ui.theme.AplicacionClashRoyaleTheme

@Composable
fun PantallaRecuperar(
    cargando: Boolean,
    error: String?,
    mensaje: String?,
    onEnviar: (String) -> Unit,
    onVolverLogin: () -> Unit
) {

    var email by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = !email.contains("@")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Recuperar contraseña",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Introduce tu correo electrónico y te enviaremos un enlace para cambiar tu contraseña.",
            modifier = Modifier.padding(top = 16.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            isError = mostrarErrores && errorEmail,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        if (mostrarErrores && errorEmail) {
            Text(
                text = "Introduce un correo válido",
                color = MaterialTheme.colorScheme.error
            )
        }

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (mensaje != null) {
            Text(
                text = mensaje,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Button(
            onClick = {
                mostrarErrores = true

                if (!errorEmail) {
                    onEnviar(email.trim())
                }
            },
            enabled = !cargando,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            if (cargando) {
                CircularProgressIndicator()
            } else {
                Text("Enviar correo")
            }
        }


        TextButton(onClick = onVolverLogin) {
            Text("Volver al inicio de sesión")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun VistaPreviaRecuperar() {
    AplicacionClashRoyaleTheme {
        PantallaRecuperar(
            cargando = false,
            error = null,
            mensaje = null,
            onEnviar = {},
            onVolverLogin = {}
        )
    }
}
