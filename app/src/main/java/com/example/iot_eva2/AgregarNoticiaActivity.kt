package com.ritur.eva3.noticiasapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ritur.eva3.noticiasapp.databinding.ActivityAgregarNoticiaBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AgregarNoticiaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAgregarNoticiaBinding
    private lateinit var firestore: FirebaseFirestore
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgregarNoticiaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore = FirebaseFirestore.getInstance()
        firebaseAuth = FirebaseAuth.getInstance()

        binding.btnGuardarNoticia.setOnClickListener {
            saveNoticiaToFirestore()
        }
    }

    private fun saveNoticiaToFirestore() {
        val titulo = binding.etTitulo.text.toString().trim()
        val autor = binding.etAutor.text.toString().trim()
        val resumen = binding.etResumen.text.toString().trim()
        val contenido = binding.etContenido.text.toString().trim()
        val imageUrl = binding.etImageUrl.text.toString().trim()
        val creatorId = firebaseAuth.currentUser?.uid

        if (titulo.isEmpty() || autor.isEmpty() || resumen.isEmpty() || contenido.isEmpty() || imageUrl.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (creatorId == null) {
            Toast.makeText(this, "Error: No se pudo obtener el ID del usuario", Toast.LENGTH_SHORT).show()
            return
        }

        val noticia = Noticia(titulo = titulo, autor = autor, resumen = resumen, contenido = contenido, imageUrl = imageUrl, creatorId = creatorId)
        firestore.collection("noticias")
            .add(noticia)
            .addOnSuccessListener {
                Toast.makeText(this, "Noticia guardada con éxito", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar la noticia: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
