
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aplicacionclashroyale.R
import com.example.aplicacionclashroyale.ui.theme.AplicacionClashRoyaleTheme

@Composable
fun PantallaLogin(
    cargando: Boolean,
    error: String?,
    onEntrar: (String, String) -> Unit,
    onIrARegistro: () -> Unit,
    onIrARecuperar: () -> Unit,
    onEntrarInvitado: () -> Unit
) {

    var email by rememberSaveable { mutableStateOf("") }
    var clave by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = !email.contains("@")
    val errorClave = clave.length < 6

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Logo
        Image(
            painter = painterResource(R.drawable.logo_clash_wiki),
            contentDescription = "Logo Clash Wiki",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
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
            Text(
                "Introduce un correo válido",
                color = MaterialTheme.colorScheme.error
            )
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
            Text(
                "Mínimo 6 caracteres",
                color = MaterialTheme.colorScheme.error
            )
        }

        // Error de Firebase
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Botón para iniciar sesión
        Button(
            onClick = {
                mostrarErrores = true

                if (!errorEmail && !errorClave) {
                    onEntrar(email.trim(), clave)
                }
            },
            enabled = !cargando,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            if (cargando) {
                CircularProgressIndicator(
                    modifier = Modifier.height(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("Acceder")
            }
        }

        // Recuperar contraseña
        TextButton(
            onClick = onIrARecuperar,
            enabled = !cargando
        ) {
            Text("¿Has olvidado la contraseña?")
        }

        // Ir al registro
        TextButton(
            onClick = onIrARegistro,
            enabled = !cargando
        ) {
            Text("¿No tienes cuenta? Regístrate")
        }

        // Entrar como invitado
        TextButton(
            onClick = onEntrarInvitado,
            enabled = !cargando
        ) {
            Text("Entrar como invitado")
        }
    }
}

// Vista previa de la pantalla
@Preview(showBackground = true)
@Composable
fun VistaPreviaLogin() {
    AplicacionClashRoyaleTheme {
        PantallaLogin(
            cargando = false,
            error = null,
            onEntrar = { _, _ -> },
            onIrARegistro = {},
            onIrARecuperar = {},
            onEntrarInvitado = {}
        )
    }
}
