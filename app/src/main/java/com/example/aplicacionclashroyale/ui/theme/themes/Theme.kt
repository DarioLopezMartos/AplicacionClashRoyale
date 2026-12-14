
package com.example.aplicacionclashroyale.ui.theme.themes

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.aplicacionclashroyale.ui.theme.AzulOscuro
import com.example.aplicacionclashroyale.ui.theme.AzulBoton
import com.example.aplicacionclashroyale.ui.theme.AzulBarra
import com.example.aplicacionclashroyale.ui.theme.FondoClaro
import com.example.aplicacionclashroyale.ui.theme.RojoEliminar
import com.example.aplicacionclashroyale.ui.theme.Typography

private val EsquemaClash = lightColorScheme(
    primary = AzulBoton,
    onPrimary = Color.White,
    primaryContainer = AzulBarra,
    onPrimaryContainer = Color.White,
    secondary = AzulBarra,
    onSecondary = Color.White,
    secondaryContainer = FondoClaro,
    onSecondaryContainer = AzulOscuro,
    background = FondoClaro,
    onBackground = AzulOscuro,
    surface = Color.White,
    onSurface = AzulOscuro,
    surfaceVariant = Color(0xFFD8E8FA),
    onSurfaceVariant = AzulOscuro,
    outline = AzulBarra,
    error = RojoEliminar,
    onError = Color.White
)

@Composable
fun AplicacionClashRoyaleTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EsquemaClash,
        typography = Typography,
        content = content
    )
}
