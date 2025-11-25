package com.ritur.eva3.noticiasapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ritur.eva3.noticiasapp.databinding.ActivityEditarNoticiaBinding
import com.google.firebase.firestore.FirebaseFirestore

class EditarNoticiaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditarNoticiaBinding
    private lateinit var firestore: FirebaseFirestore
    private var noticia: Noticia? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditarNoticiaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore = FirebaseFirestore.getInstance()

        // Recibir la noticia de la actividad anterior
        noticia = intent.getParcelableExtra("noticia_a_editar")

        if (noticia == null) {
            Toast.makeText(this, "Error: No se pudo cargar la noticia para editar", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        // Rellenar los campos con los datos actuales de la noticia
        binding.etTitulo.setText(noticia?.titulo)
        binding.etResumen.setText(noticia?.resumen)
        binding.etContenido.setText(noticia?.contenido)

        binding.btnGuardarCambios.setOnClickListener {
            guardarCambios()
        }
    }

    private fun guardarCambios() {
        val nuevoTitulo = binding.etTitulo.text.toString().trim()
        val nuevoResumen = binding.etResumen.text.toString().trim()
        val nuevoContenido = binding.etContenido.text.toString().trim()

        if (nuevoTitulo.isEmpty() || nuevoResumen.isEmpty() || nuevoContenido.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val noticiaId = noticia?.id
        if (noticiaId == null) {
            Toast.makeText(this, "Error: ID de la noticia no encontrado", Toast.LENGTH_SHORT).show()
            return
        }

        // Crear un mapa solo con los campos que se van a actualizar
        val updates = mapOf(
            "titulo" to nuevoTitulo,
            "resumen" to nuevoResumen,
            "contenido" to nuevoContenido
        )

        // Actualizar el documento en Firestore
        firestore.collection("noticias").document(noticiaId)
            .update(updates)
            .addOnSuccessListener {
                Toast.makeText(this, "Noticia actualizada con éxito", Toast.LENGTH_SHORT).show()
                finish() // Volver a la pantalla Home
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al actualizar la noticia: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
