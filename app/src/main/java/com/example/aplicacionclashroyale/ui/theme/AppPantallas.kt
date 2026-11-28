
package com.example.aplicacionclashroyale.ui.theme

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.aplicacionclashroyale.AuthRepository
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoCarta
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoEliminarCarta
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaDetalle
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaLogin
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPresentacion
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPrincipal
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaRecuperar
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaRegistro

@Composable
fun AppPantallas() {

    var pantalla by remember {
        mutableStateOf("presentacion")
    }

    var cargando by remember {
        mutableStateOf(false)
    }

    var error by remember {
        mutableStateOf<String?>(null)
    }

    var mensaje by remember {
        mutableStateOf<String?>(null)
    }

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

    val cartas = CartaRepository.obtenerCartas()

    val cartaSeleccionada = cartas.find {
        it.id == cartaSeleccionadaId
    }

    BackHandler(
        enabled = pantalla == "registro" ||
                pantalla == "recuperar" ||
                cartaSeleccionadaId != null
    ) {
        if (cartaSeleccionadaId != null) {
            cartaSeleccionadaId = null
        } else {
            pantalla = "login"
            error = null
            mensaje = null
        }
    }

    if (pantalla == "presentacion") {

        PantallaPresentacion(
            continuar = {
                // Cerramos cualquier sesión anterior
                AuthRepository.cerrarSesion()

                error = null
                mensaje = null

                pantalla = "login"
            }
        )

    } else if (pantalla == "login") {

        PantallaLogin(
            cargando = cargando,
            error = error,

            onEntrar = { email, clave ->

                cargando = true
                error = null

                AuthRepository.iniciarSesion(
                    email,
                    clave
                ) { correcto, mensajeError ->

                    cargando = false

                    if (correcto) {
                        error = null
                        pantalla = "principal"
                    } else {
                        error = mensajeError
                    }
                }
            },

            onIrARegistro = {
                error = null
                mensaje = null
                pantalla = "registro"
            },

            onIrARecuperar = {
                error = null
                mensaje = null
                pantalla = "recuperar"
            }
        )

    } else if (pantalla == "registro") {

        PantallaRegistro(
            cargando = cargando,
            error = error,

            onRegistrar = { email, clave ->

                cargando = true
                error = null

                AuthRepository.registrar(
                    email,
                    clave
                ) { correcto, mensajeError ->

                    cargando = false

                    if (correcto) {

                        AuthRepository.cerrarSesion()

                        error = null
                        mensaje = null
                        pantalla = "login"

                    } else {
                        error = mensajeError
                    }
                }
            },

            onVolverLogin = {
                error = null
                pantalla = "login"
            }
        )

    } else if (pantalla == "recuperar") {

        PantallaRecuperar(
            cargando = cargando,
            error = error,
            mensaje = mensaje,

            onEnviar = { email ->

                cargando = true
                error = null
                mensaje = null

                AuthRepository.recuperarContrasena(
                    email
                ) { correcto, mensajeError ->

                    cargando = false

                    if (correcto) {
                        mensaje = "Correo de recuperación enviado."
                        error = null
                    } else {
                        error = mensajeError
                        mensaje = null
                    }
                }
            },

            onVolverLogin = {
                error = null
                mensaje = null
                pantalla = "login"
            }
        )

    } else if (pantalla == "principal") {

        if (cartaSeleccionada == null) {

            PantallaPrincipal(
                seleccionarCarta = { id ->
                    cartaSeleccionadaId = id
                },

                crearCarta = {
                    mostrarDialogoCrear = true
                },

                cerrarSesion = {
                    AuthRepository.cerrarSesion()

                    cartaSeleccionadaId = null
                    error = null
                    mensaje = null

                    pantalla = "login"
                }
            )

        } else {

            PantallaDetalle(
                carta = cartaSeleccionada,

                volverLista = {
                    cartaSeleccionadaId = null
                },

                editarCarta = {
                    mostrarDialogoEditar = true
                },

                eliminarCarta = {
                    mostrarDialogoEliminar = true
                }
            )
        }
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
