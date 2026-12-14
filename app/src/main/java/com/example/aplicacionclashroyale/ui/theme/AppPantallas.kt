
package com.example.aplicacionclashroyale.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.aplicacionclashroyale.AuthRepository
import com.example.aplicacionclashroyale.model.Carta
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.repository.CartasComunesRepository
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoCarta
import com.example.aplicacionclashroyale.ui.theme.dialogs.DialogoEliminarCarta
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaCartasComunes
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaDetalle
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaInicio
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaLogin
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPresentacion
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaPrincipal
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaRecuperar
import com.example.aplicacionclashroyale.ui.theme.screens.PantallaRegistro

@Composable
fun AppPantallas() {
    val navController = rememberNavController()

    var cargando by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var mensaje by remember { mutableStateOf<String?>(null) }

    NavHost(
        navController = navController,
        startDestination = "presentacion"
    ) {
        // Pantalla de presentación
        composable("presentacion") {
            PantallaPresentacion(
                continuar = {
                    AuthRepository.cerrarSesion()
                    error = null
                    mensaje = null

                    navController.navigate("login") {
                        popUpTo("presentacion") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Pantalla de inicio de sesión
        composable("login") {
            PantallaLogin(
                cargando = cargando,
                error = error,
                onEntrar = { email, clave ->
                    cargando = true
                    error = null

                    AuthRepository.iniciarSesion(email, clave) { correcto, mensajeError ->
                        cargando = false

                        if (correcto) {
                            error = null

                            navController.navigate("zona") {
                                popUpTo("login") {
                                    inclusive = true
                                }
                            }
                        } else {
                            error = mensajeError
                        }
                    }
                },
                onIrARegistro = {
                    error = null
                    mensaje = null
                    navController.navigate("registro")
                },
                onIrARecuperar = {
                    error = null
                    mensaje = null
                    navController.navigate("recuperar")
                },
                onEntrarInvitado = {
                    cargando = true
                    error = null

                    AuthRepository.iniciarSesionAnonima { correcto, mensajeError ->
                        cargando = false

                        if (correcto) {
                            error = null

                            navController.navigate("zona") {
                                popUpTo("login") {
                                    inclusive = true
                                }
                            }
                        } else {
                            error = mensajeError
                        }
                    }
                }
            )
        }

        // Pantalla de registro
        composable("registro") {
            PantallaRegistro(
                cargando = cargando,
                error = error,
                onRegistrar = { email, clave ->
                    cargando = true
                    error = null

                    AuthRepository.registrar(email, clave) { correcto, mensajeError ->
                        cargando = false

                        if (correcto) {
                            AuthRepository.cerrarSesion()
                            error = null
                            mensaje = null

                            navController.popBackStack(
                                route = "login",
                                inclusive = false
                            )
                        } else {
                            error = mensajeError
                        }
                    }
                },
                onVolverLogin = {
                    error = null
                    navController.popBackStack()
                }
            )
        }

        // Pantalla de recuperación de contraseña
        composable("recuperar") {
            PantallaRecuperar(
                cargando = cargando,
                error = error,
                mensaje = mensaje,
                onEnviar = { email ->
                    cargando = true
                    error = null
                    mensaje = null

                    AuthRepository.recuperarContrasena(email) { correcto, mensajeError ->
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
                    navController.popBackStack()
                }
            )
        }

        // Zona autenticada
        composable("zona") {
            ZonaAutenticada(
                cerrarSesion = {
                    AuthRepository.cerrarSesion()
                    error = null
                    mensaje = null

                    navController.navigate("login") {
                        popUpTo("zona") {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun ZonaAutenticada(
    cerrarSesion: () -> Unit
) {
    val navController = rememberNavController()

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

    NavegacionPrincipal(
        navController = navController,
        cerrarSesion = cerrarSesion
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "inicio",
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Pantalla de inicio
            composable("inicio") {
                PantallaInicio(
                    verCartas = {
                        navController.navigate("misCartas")
                    }
                )
            }

            // Lista de cartas propias
            composable("misCartas") {
                PantallaPrincipal(
                    seleccionarCarta = { id ->
                        cartaSeleccionadaId = id
                        navController.navigate("detalle/$id")
                    },
                    crearCarta = {
                        mostrarDialogoCrear = true
                    }
                )
            }

            // Lista de cartas de colección
            composable("cartasComunes") {
                PantallaCartasComunes(
                    seleccionarCarta = { id ->
                        navController.navigate("detalleColeccion/$id")
                    }
                )
            }

            // Detalle de una carta propia
            composable(
                route = "detalle/{cartaId}",
                arguments = listOf(
                    navArgument("cartaId") {
                        type = NavType.IntType
                    }
                )
            ) { entrada ->

                val cartaId = entrada.arguments?.getInt("cartaId")

                val carta = cartas.find {
                    it.id == cartaId
                }

                if (carta != null) {
                    PantallaDetalle(
                        carta = carta,
                        editarCarta = {
                            cartaSeleccionadaId = carta.id
                            mostrarDialogoEditar = true
                        },
                        eliminarCarta = {
                            cartaSeleccionadaId = carta.id
                            mostrarDialogoEliminar = true
                        },
                        editable = true
                    )
                }
            }

            // Detalle de una carta de colección
            composable(
                route = "detalleColeccion/{cartaId}",
                arguments = listOf(
                    navArgument("cartaId") {
                        type = NavType.IntType
                    }
                )
            ) { entrada ->

                val cartaId = entrada.arguments?.getInt("cartaId")

                val carta = CartasComunesRepository
                    .obtenerCartasComunes()
                    .find {
                        it.id == cartaId
                    }

                if (carta != null) {
                    PantallaDetalle(
                        carta = carta,
                        editarCarta = {},
                        eliminarCarta = {},
                        editable = false
                    )
                }
            }
        }
    }

    // Diálogo para crear una carta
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

    // Diálogo para editar una carta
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

    // Diálogo para eliminar una carta
    if (mostrarDialogoEliminar && cartaSeleccionada != null) {
        DialogoEliminarCarta(
            carta = cartaSeleccionada,
            confirmarEliminar = {
                CartaRepository.eliminarCarta(cartaSeleccionada.id)
                mostrarDialogoEliminar = false
                cartaSeleccionadaId = null
                navController.popBackStack()
            },
            cancelar = {
                mostrarDialogoEliminar = false
            }
        )
    }
}
