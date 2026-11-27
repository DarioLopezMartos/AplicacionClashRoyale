
package com.example.aplicacionclashroyale

import com.google.firebase.auth.FirebaseAuth

object AuthRepository {

    // Obtener la instancia de Firebase Authentication
    private val auth = FirebaseAuth.getInstance()

    // Comprobar si hay un usuario con sesión iniciada
    fun usuarioAutenticado(): Boolean {
        return auth.currentUser != null
    }

    // Registrar un usuario nuevo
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
                        tarea.exception?.localizedMessage ?: "No se ha podido crear la cuenta"
                    )
                }
            }
    }

    // Iniciar sesión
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
                        tarea.exception?.localizedMessage ?: "No se ha podido iniciar sesión"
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
                        tarea.exception?.localizedMessage ?: "No se ha podido enviar el correo"
                    )
                }
            }
    }

    // Cerrar sesión
    fun cerrarSesion() {
        auth.signOut()
    }
}
