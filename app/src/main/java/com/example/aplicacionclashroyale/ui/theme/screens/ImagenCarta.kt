
package com.example.aplicacionclashroyale.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun ImagenCarta(nombre: String) {

    val contexto = LocalContext.current

    // Relacionar el nombre de la carta con su imagen
    val nombreImagen = when (nombre) {
        "Caballero" -> "knight"
        "Gigante" -> "giant"
        "Mosquetera" -> "musketeer"
        "Mini P.E.K.K.A." -> "mini_pekka"
        "Mago" -> "wizard"
        "Dragón Bebé" -> "baby_dragon"
        "Arqueras" -> "archers"
        "Valquiria" -> "valkyrie"
        "Príncipe" -> "prince"
        "Globo bombástico" -> "balloon"
        "Bruja" -> "witch"
        "Ejército de esqueletos" -> "skeleton_army"

        "P.E.K.K.A." -> "pekka"
        "Megacaballero" -> "mega_knight"
        "Minero" -> "miner"
        "Princesa" -> "princess"
        "Espíritu de hielo" -> "ice_spirit"

        else -> ""
    }

    // Buscar la imagen dentro de drawable
    val imagenId = contexto.resources.getIdentifier(
        nombreImagen,
        "drawable",
        contexto.packageName
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        if (imagenId != 0) {
            Image(
                painter = painterResource(id = imagenId),
                contentDescription = nombre,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        } else {
            Text(
                text = "Sin imagen",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(4.dp)
            )
        }
    }
}
