
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aplicacionclashroyale.ui.theme.AplicacionClashRoyaleTheme

@Composable
fun PantallaRegistro(
    cargando: Boolean,
    error: String?,
    onRegistrar: (String, String) -> Unit,
    onVolverLogin: () -> Unit
) {

    var email by rememberSaveable { mutableStateOf("") }
    var clave by rememberSaveable { mutableStateOf("") }
    var repetirClave by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }


    val errorEmail = !email.contains("@")
    val errorClave = clave.length < 6
    val errorRepetirClave = clave != repetirClave


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Crear cuenta",
            style = MaterialTheme.typography.headlineMedium
        )

        // Correo electrónico
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            isError = mostrarErrores && errorEmail,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        if (mostrarErrores && errorEmail) {
            Text("Introduce un correo válido", color = MaterialTheme.colorScheme.error)
        }

        // Contraseña
        OutlinedTextField(
            value = clave,
            onValueChange = { clave = it },
            label = { Text("Contraseña") },
            singleLine = true,
            isError = mostrarErrores && errorClave,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        if (mostrarErrores && errorClave) {
            Text("Mínimo 6 caracteres", color = MaterialTheme.colorScheme.error)
        }

        // Repetir contraseña
        OutlinedTextField(
            value = repetirClave,
            onValueChange = { repetirClave = it },
            label = { Text("Repetir contraseña") },
            singleLine = true,
            isError = mostrarErrores && errorRepetirClave,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        if (mostrarErrores && errorRepetirClave) {
            Text("Las contraseñas no coinciden", color = MaterialTheme.colorScheme.error)
        }

        // Error de Firebase
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Botón para crear la cuenta
        Button(
            onClick = {
                mostrarErrores = true

                if (!errorEmail && !errorClave && !errorRepetirClave) {
                    onRegistrar(email.trim(), clave)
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
                Text("Registrarse")
            }
        }

        // Volver al inicio de sesión
        TextButton(onClick = onVolverLogin) {
            Text("Ya tengo una cuenta")
        }
    }
}

// Vista previa de la pantalla
@Preview(showBackground = true)
@Composable
fun VistaPreviaRegistro() {
    AplicacionClashRoyaleTheme {
        PantallaRegistro(
            cargando = false,
            error = null,
            onRegistrar = { _, _ -> },
            onVolverLogin = {}
        )
    }
}
