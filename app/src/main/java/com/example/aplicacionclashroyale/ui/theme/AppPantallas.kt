package com.example.aplicacionclashroyale.ui.theme

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoCarta
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoEliminarCarta
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaDetalle
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPresentacion
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPrincipal

@Composable
fun AppPantallas() {

    var cartaSeleccionadaId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    var mostrarDialogoCrear by rememberSaveable {
        mutableStateOf(false)
    }

    var mostrarDialogoEditar by rememberSaveable {
        mutableStateOf(false)
    }

    var mostrarDialogoEliminar by rememberSaveable {
        mutableStateOf(false)
    }

    var mostrarPresentacion by rememberSaveable {
        mutableStateOf(true)
    }

    val cartas = CartaRepository.obtenerCartas()

    val cartaSeleccionada = cartas.find {
        it.id == cartaSeleccionadaId
    }

    BackHandler(
        enabled = cartaSeleccionadaId != null
    ) {
        cartaSeleccionadaId = null
    }

    if (mostrarPresentacion) {

        PantallaPresentacion(
            continuar = {
                mostrarPresentacion = false
            }
        )

    } else if (cartaSeleccionada == null) {

        PantallaPrincipal(
            seleccionarCarta = { id ->
                cartaSeleccionadaId = id
            },
            crearCarta = {
                mostrarDialogoCrear = true
            }
        )

    } else {

        PantallaDetalle(
            carta = cartaSeleccionada,
            volverLista = { cartaSeleccionadaId = null },
            editarCarta = { mostrarDialogoEditar = true },
            eliminarCarta = { mostrarDialogoEliminar = true }
        )
    }

    if (mostrarDialogoCrear) {

        DialogoCarta(
            carta = null,

            guardarCarta = { nombre, rareza, elixir, descripcion ->

                CartaRepository.agregarCarta(
                    nombre,
                    rareza,
                    elixir,
                    descripcion
                )

                mostrarDialogoCrear = false
            },

            cancelar = {
                mostrarDialogoCrear = false
            }
        )
    }

    if (mostrarDialogoEditar && cartaSeleccionada != null) {

        DialogoCarta(
            carta = cartaSeleccionada,

            guardarCarta = { nombre, rareza, elixir, descripcion ->

                val cartaActualizada = Carta(
                    id = cartaSeleccionada.id,
                    nombre = nombre,
                    rareza = rareza,
                    elixir = elixir,
                    descripcion = descripcion
                )

                CartaRepository.actualizarCarta(cartaActualizada)

                mostrarDialogoEditar = false
            },

            cancelar = {
                mostrarDialogoEditar = false
            }
        )
    }

    if (mostrarDialogoEliminar && cartaSeleccionada != null) {

        DialogoEliminarCarta(
            carta = cartaSeleccionada,

            confirmarEliminar = {

                CartaRepository.eliminarCarta(
                    cartaSeleccionada.id
                )

                mostrarDialogoEliminar = false
                cartaSeleccionadaId = null
            },

            cancelar = {
                mostrarDialogoEliminar = false
            }
        )
    }
}
