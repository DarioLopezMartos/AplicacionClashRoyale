
package com.example.aplicacionclashroyale.ui.theme

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavegacionPrincipal(
    navController: NavHostController,
    cerrarSesion: () -> Unit,
    contenido: @Composable (PaddingValues) -> Unit
) {
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    val esDetalle = rutaActual?.startsWith("detalle") == true

    val titulo = when (rutaActual) {
        "inicio" -> "Clash Wiki"
        "misCartas" -> "Mis cartas"
        "cartasComunes" -> "Colección"
        else -> "Detalle de carta"
    }

    val estadoMenu = rememberDrawerState(initialValue = DrawerValue.Closed)
    val alcance = rememberCoroutineScope()

    var mostrarOpciones by remember { mutableStateOf(false) }
    var mostrarAcercaDe by remember { mutableStateOf(false) }
    var mostrarAyuda by remember { mutableStateOf(false) }

    ModalNavigationDrawer(
        drawerState = estadoMenu,
        gesturesEnabled = !esDetalle,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = AzulOscuro,
                drawerContentColor = Color.White
            ) {
                Text(
                    text = "Clash Wiki",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Inicio") },
                    selected = rutaActual == "inicio",
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = null)
                    },
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = Color.White,
                        unselectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        selectedIconColor = Color.White,
                        selectedContainerColor = AzulBoton
                    ),
                    onClick = {
                        alcance.launch { estadoMenu.close() }
                        navController.navigate("inicio") {
                            popUpTo("inicio") { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Mis cartas") },
                    selected = rutaActual == "misCartas",
                    icon = {
                        Icon(Icons.Default.List, contentDescription = null)
                    },
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = Color.White,
                        unselectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        selectedIconColor = Color.White,
                        selectedContainerColor = AzulBoton
                    ),
                    onClick = {
                        alcance.launch { estadoMenu.close() }
                        navController.navigate("misCartas") {
                            popUpTo("inicio") { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Colección") },
                    selected = rutaActual == "cartasComunes",
                    icon = {
                        Icon(Icons.Default.List, contentDescription = null)
                    },
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = Color.White,
                        unselectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        selectedIconColor = Color.White,
                        selectedContainerColor = AzulBoton
                    ),
                    onClick = {
                        alcance.launch { estadoMenu.close() }
                        navController.navigate("cartasComunes") {
                            popUpTo("inicio") { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = Color.White,
                        unselectedIconColor = Color.White
                    ),
                    onClick = {
                        alcance.launch {
                            estadoMenu.close()
                            cerrarSesion()
                        }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(titulo)
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                if (esDetalle) {
                                    navController.popBackStack()
                                } else {
                                    alcance.launch { estadoMenu.open() }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (esDetalle) {
                                    Icons.Default.ArrowBack
                                } else {
                                    Icons.Default.Menu
                                },
                                contentDescription = if (esDetalle) {
                                    "Volver"
                                } else {
                                    "Abrir menú"
                                }
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { mostrarAcercaDe = true }
                        ) {
                            Icon(
                                Icons.Default.Info,
                                contentDescription = "Información"
                            )
                        }

                        IconButton(
                            onClick = { mostrarOpciones = true }
                        ) {
                            Icon(
                                Icons.Default.MoreVert,
                                contentDescription = "Más opciones"
                            )
                        }

                        DropdownMenu(
                            expanded = mostrarOpciones,
                            onDismissRequest = {
                                mostrarOpciones = false
                            }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Acerca de Clash Wiki") },
                                onClick = {
                                    mostrarOpciones = false
                                    mostrarAcercaDe = true
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Ayuda") },
                                onClick = {
                                    mostrarOpciones = false
                                    mostrarAyuda = true
                                }
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = AzulBarra,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    )
                )
            },
            bottomBar = {
                if (!esDetalle) {
                    NavigationBar(
                        containerColor = AzulBarra,
                        contentColor = Color.White
                    ) {
                        NavigationBarItem(
                            selected = rutaActual == "inicio",
                            onClick = {
                                navController.navigate("inicio") {
                                    popUpTo("inicio") { inclusive = false }
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(Icons.Default.Home, contentDescription = null)
                            },
                            label = { Text("Inicio") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                unselectedIconColor = Color.White,
                                unselectedTextColor = Color.White,
                                indicatorColor = AzulBoton
                            )
                        )

                        NavigationBarItem(
                            selected = rutaActual == "misCartas",
                            onClick = {
                                navController.navigate("misCartas") {
                                    popUpTo("inicio") { inclusive = false }
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(Icons.Default.List, contentDescription = null)
                            },
                            label = { Text("Mis cartas") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                unselectedIconColor = Color.White,
                                unselectedTextColor = Color.White,
                                indicatorColor = AzulBoton
                            )
                        )

                        NavigationBarItem(
                            selected = rutaActual == "cartasComunes",
                            onClick = {
                                navController.navigate("cartasComunes") {
                                    popUpTo("inicio") { inclusive = false }
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(Icons.Default.List, contentDescription = null)
                            },
                            label = { Text("Colección") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                unselectedIconColor = Color.White,
                                unselectedTextColor = Color.White,
                                indicatorColor = AzulBoton
                            )
                        )
                    }
                }
            }
        ) { paddingValues ->
            contenido(paddingValues)
        }
    }

    if (mostrarAcercaDe) {
        AlertDialog(
            onDismissRequest = {
                mostrarAcercaDe = false
            },
            title = {
                Text("Acerca de Clash Wiki")
            },
            text = {
                Text("Clash Wiki es una aplicación para consultar y gestionar información de cartas de Clash Royale.")
            },
            confirmButton = {
                TextButton(
                    onClick = { mostrarAcercaDe = false }
                ) {
                    Text("Aceptar")
                }
            }
        )
    }

    if (mostrarAyuda) {
        AlertDialog(
            onDismissRequest = {
                mostrarAyuda = false
            },
            title = {
                Text("Ayuda")
            },
            text = {
                Text("Utiliza el menú inferior o el menú lateral para navegar entre Inicio, Mis cartas y Cartas comunes. En Mis cartas puedes gestionar tus cartas y en Cartas comunes puedes consultar las cartas compartidas.")
            },
            confirmButton = {
                TextButton(
                    onClick = { mostrarAyuda = false }
                ) {
                    Text("Aceptar")
                }
            }
        )
    }
}
