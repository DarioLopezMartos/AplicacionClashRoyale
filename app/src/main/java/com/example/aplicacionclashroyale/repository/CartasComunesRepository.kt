
package com.example.aplicacionclashroyale.repository

import com.example.aplicacionclashroyale.model.Carta

// Repositorio encargado de proporcionar las cartas comunes
object CartasComunesRepository {

    // Lista fija de cartas compartidas
    private val cartas = listOf(
        Carta(
            1001,
            "P.E.K.K.A.",
            "Épica",
            7,
            "Una unidad muy resistente que causa mucho daño a un único enemigo."
        ),
        Carta(
            1002,
            "Megacaballero",
            "Legendaria",
            7,
            "Una unidad resistente que salta sobre sus enemigos y realiza ataques de área."
        ),
        Carta(
            1003,
            "Minero",
            "Legendaria",
            3,
            "Puede aparecer en cualquier parte de la arena para atacar a sus objetivos."
        ),
        Carta(
            1004,
            "Princesa",
            "Legendaria",
            3,
            "Ataca desde una gran distancia con flechas que dañan a varios enemigos."
        ),
        Carta(
            1005,
            "Espíritu de hielo",
            "Común",
            1,
            "Una unidad de bajo coste que congela brevemente a sus enemigos."
        )
    )

    // Obtener todas las cartas comunes
    fun obtenerCartasComunes(): List<Carta> = cartas
}
