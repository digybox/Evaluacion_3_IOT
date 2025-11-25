package com.ritur.eva3.noticiasapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.ritur.eva3.noticiasapp.databinding.ActivityRecuperarClaveBinding
import com.google.firebase.auth.FirebaseAuth

class RecuperarClaveActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecuperarClaveBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecuperarClaveBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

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

        // El método correcto y seguro: Enviar un correo de restablecimiento
        firebaseAuth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    mostrarDialogoDeExito()
                } else {
                    Toast.makeText(this, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun mostrarDialogoDeExito() {
        AlertDialog.Builder(this)
            .setTitle("Correo Enviado")
            .setMessage("Se ha enviado un enlace a tu correo para restablecer tu contraseña. Revisa tu bandeja de entrada.")
            .setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
                finish() // Vuelve a la pantalla de Login
            }
            .show()
    }
}
