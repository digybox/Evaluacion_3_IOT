package com.ritur.eva3.noticiasapp

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.ritur.eva3.noticiasapp.databinding.ActivityDetalleNoticiaBinding

class DetalleNoticiaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleNoticiaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleNoticiaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val noticia = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("noticia", Noticia::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Noticia>("noticia")
        }

        noticia?.let {
            binding.tvDetalleTitulo.text = it.titulo
            binding.tvDetalleResumen.text = it.resumen
            binding.tvDetalleContenido.text = it.contenido

            // Ocultar el ImageView ya que no hay imagen
            binding.ivDetalleImagen.visibility = View.GONE
        }

        binding.btnVolver.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a la anterior (Home)
        }
    }
}
