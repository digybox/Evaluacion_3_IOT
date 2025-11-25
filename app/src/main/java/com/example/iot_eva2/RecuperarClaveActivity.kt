package com.ritur.eva3.noticiasapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.ritur.eva3.noticiasapp.databinding.ActivityRecuperarClaveBinding
import com.google.firebase.auth.FirebaseAuth

class RecuperarClaveActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecuperarClaveBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecuperarClaveBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSendRecovery.setOnClickListener {
            recuperarContrasena()
        }

        binding.tvGoBackToLogin.setOnClickListener {
            finish() // Vuelve a la pantalla de Login
        }
    }

    private fun recuperarContrasena() {
        val email = binding.etRecoveryEmail.text.toString().trim()

        if (email.isEmpty()) {
            Toast.makeText(this, "Por favor, ingresa tu correo electrónico", Toast.LENGTH_SHORT).show()
            return
        }

        // Generar y mostrar una contraseña falsa para cualquier correo ingresado
        val fakePassword = generateTemporaryPassword()
        mostrarDialogoDeExito(fakePassword)
    }

    private fun generateTemporaryPassword(length: Int = 8): String {
        val allowedChars = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return (1..length)
            .map { allowedChars.random() }
            .joinToString("")
    }

    private fun mostrarDialogoDeExito(fakePassword: String) {
        AlertDialog.Builder(this)
            .setTitle("Contraseña Temporal")
            .setMessage("Tu contraseña temporal (no funcional) es: $fakePassword")
            .setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
                finish() // Vuelve a la pantalla de Login
            }
            .show()
    }
}
