package com.example.aplicacionclashroyale.ui.theme.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.model.RAREZAS

@Composable
fun DialogoCarta(
    carta: Carta?,
    guardarCarta: (String, String, Int, String) -> Unit,
    cancelar: () -> Unit
) {
    // Valores de los campos
    var nombre by remember(carta) { mutableStateOf(carta?.nombre ?: "") }
    var rareza by remember(carta) { mutableStateOf(carta?.rareza ?: "") }
    var elixir by remember(carta) { mutableStateOf(carta?.elixir?.toString() ?: "") }
    var descripcion by remember(carta) { mutableStateOf(carta?.descripcion ?: "") }

    // Mensajes de error
    var errorNombre by remember(carta) { mutableStateOf("") }
    var errorRareza by remember(carta) { mutableStateOf("") }
    var errorElixir by remember(carta) { mutableStateOf("") }
    var errorDescripcion by remember(carta) { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = cancelar,

        title = {
            Text(if (carta == null) "Nueva carta" else "Editar carta")
        },

        text = {
            Column {

                // Nombre
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        errorNombre = ""
                    },
                    label = { Text("Nombre") },
                    isError = errorNombre.isNotEmpty(),
                    singleLine = true
                )
                if (errorNombre.isNotEmpty()) {
                    Text(
                        text = errorNombre,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                // Rareza
                OutlinedTextField(
                    value = rareza,
                    onValueChange = {
                        rareza = it
                        errorRareza = ""
                    },
                    label = { Text("Rareza") },
                    isError = errorRareza.isNotEmpty(),
                    singleLine = true
                )
                if (errorRareza.isNotEmpty()) {
                    Text(
                        text = errorRareza,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                // Coste de elixir
                OutlinedTextField(
                    value = elixir,
                    onValueChange = {
                        elixir = it
                        errorElixir = ""
                    },
                    label = { Text("Coste de elixir") },
                    isError = errorElixir.isNotEmpty(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                if (errorElixir.isNotEmpty()) {
                    Text(
                        text = errorElixir,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                // Descripción
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = {
                        descripcion = it
                        errorDescripcion = ""
                    },
                    label = { Text("Descripción") },
                    isError = errorDescripcion.isNotEmpty()
                )
                if (errorDescripcion.isNotEmpty()) {
                    Text(
                        text = errorDescripcion,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }
        },

        confirmButton = {
            TextButton(
                onClick = {
                    var hayError = false

                    if (nombre.isBlank()) {
                        errorNombre = "Introduce un nombre"
                        hayError = true
                    }

                    if (rareza !in RAREZAS) {
                        errorRareza = "La rareza debe ser: ${RAREZAS.joinToString(", ")}"
                        hayError = true
                    }

                    val coste = elixir.toIntOrNull()
                    if (coste == null || coste !in 1..10) {
                        errorElixir = "Introduce un valor entre 1 y 10"
                        hayError = true
                    }

                    if (descripcion.isBlank()) {
                        errorDescripcion = "Introduce una descripción"
                        hayError = true
                    }

                    if (!hayError && coste != null) {
                        guardarCarta(nombre, rareza, coste, descripcion)
                    }
                }
            ) {
                Text("Guardar")
            }
        },

        dismissButton = {
            TextButton(onClick = cancelar) {
                Text("Cancelar")
            }
        }
    )
}

// Diálogo para confirmar la eliminación de una carta
@Composable
fun DialogoEliminarCarta(
    carta: Carta,
    confirmarEliminar: () -> Unit,
    cancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = cancelar,
        title = { Text("Eliminar carta") },
        text = { Text("¿Estás seguro de que quieres eliminar ${carta.nombre}?") },
        confirmButton = {
            TextButton(onClick = confirmarEliminar) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = cancelar) {
                Text("Cancelar")
            }
        }
    )
}