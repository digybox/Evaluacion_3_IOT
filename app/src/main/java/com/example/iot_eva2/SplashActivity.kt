package com.ritur.eva3.noticiasapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class SplashActivity : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        firebaseAuth = FirebaseAuth.getInstance()

        Handler(Looper.getMainLooper()).postDelayed({
            checkUserStatus()
        }, 3000) // 3 segundos de duración
    }

    private fun checkUserStatus() {
        if (firebaseAuth.currentUser != null) {
            // Usuario ya ha iniciado sesión, ir a Home
            startActivity(Intent(this, HomeActivity::class.java))
        } else {
            // No hay sesión activa, ir a Login
            startActivity(Intent(this, LoginActivity::class.java))
        }
        finish() // Finaliza SplashActivity para que no se pueda volver a ella
    }
}
