
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.material3.rememberDrawerState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplicacionclashroyale.repository.CartaRepository
import com.example.aplicacionclashroyale.ui.theme.AplicacionClashRoyaleTheme
import kotlinx.coroutines.launch

@Composable
fun PantallaPrincipal(
    seleccionarCarta: (Int) -> Unit,
    crearCarta: () -> Unit,
    cerrarSesion: () -> Unit
) {
    val cartas = CartaRepository.obtenerCartas()

    // Menú lateral.
    val estadoMenu = rememberDrawerState(initialValue = DrawerValue.Closed)
    val alcance = rememberCoroutineScope()


    ModalNavigationDrawer(
        drawerState = estadoMenu,
        drawerContent = {
            ModalDrawerSheet {

                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Clash Wiki",
                        fontSize = 24.sp,
                        color = Color(0xFF0D47A1)
                    )
                }

                // Opción para volver al listado de cartas.
                NavigationDrawerItem(
                    label = { Text("Cartas") },
                    selected = true,
                    onClick = {
                        alcance.launch {
                            estadoMenu.close()
                        }
                    },
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                // Opción para cerrar sesión.
                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    onClick = {
                        alcance.launch {
                            estadoMenu.close()
                            cerrarSesion()
                        }
                    },
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            }
        }
    ) {

        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = crearCarta) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Añadir carta"
                    )
                }
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {


                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    IconButton(
                        onClick = {
                            alcance.launch {
                                estadoMenu.open()
                            }
                        }
                    ) {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = "Abrir menú"
                        )
                    }

                    Text(
                        text = "Clash Wiki - Cartas",
                        fontSize = 26.sp,
                        color = Color(0xFF0D47A1),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cartas, key = { it.id }) { carta ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    seleccionarCarta(carta.id)
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = carta.nombre,
                                    fontSize = 20.sp
                                )

                                Text(
                                    text = "Rareza: ${carta.rareza}",
                                    fontSize = 14.sp
                                )

                                Text(
                                    text = "Coste de elixir: ${carta.elixir}",
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaPrincipal() {
    AplicacionClashRoyaleTheme {
        PantallaPrincipal(
            seleccionarCarta = {},
            crearCarta = {},
            cerrarSesion = {}
        )
    }
}
