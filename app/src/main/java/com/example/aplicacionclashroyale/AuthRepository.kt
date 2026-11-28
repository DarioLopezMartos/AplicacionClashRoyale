
package com.example.aplicacionclashroyale

import com.google.firebase.auth.FirebaseAuth

object AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    // Registrar un usuario
    fun registrar(
        email: String,
        password: String,
        resultado: (Boolean, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    resultado(true, null)
                } else {
                    resultado(
                        false,
                        tarea.exception?.localizedMessage
                            ?: "No se ha podido crear la cuenta"
                    )
                }
            }
    }

    // Iniciar sesión con correo y contraseña
    fun iniciarSesion(
        email: String,
        password: String,
        resultado: (Boolean, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    resultado(true, null)
                } else {
                    resultado(
                        false,
                        tarea.exception?.localizedMessage
                            ?: "No se ha podido iniciar sesión"
                    )
                }
            }
    }

    // Iniciar sesión como invitado
    fun iniciarSesionAnonima(
        resultado: (Boolean, String?) -> Unit
    ) {
        auth.signInAnonymously()
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    resultado(true, null)
                } else {
                    resultado(
                        false,
                        tarea.exception?.localizedMessage
                            ?: "No se ha podido entrar como invitado"
                    )
                }
            }
    }

    // Enviar correo para recuperar la contraseña
    fun recuperarContrasena(
        email: String,
        resultado: (Boolean, String?) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    resultado(true, null)
                } else {
                    resultado(
                        false,
                        tarea.exception?.localizedMessage
                            ?: "No se ha podido enviar el correo"
                    )
                }
            }
    }

    // Cerrar sesión
    fun cerrarSesion() {
        auth.signOut()
    }
}
