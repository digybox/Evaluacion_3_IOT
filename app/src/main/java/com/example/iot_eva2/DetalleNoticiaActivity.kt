package com.ritur.eva3.noticiasapp

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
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
            binding.tvDetalleAutor.text = it.autor
            binding.tvDetalleResumen.text = it.resumen
            binding.tvDetalleContenido.text = it.contenido

            if (!it.imageUrl.isNullOrEmpty()) {
                binding.ivDetalleImagen.visibility = View.VISIBLE
                Glide.with(this)
                    .load(it.imageUrl)
                    .into(binding.ivDetalleImagen)
            } else {
                binding.ivDetalleImagen.visibility = View.GONE
            }
        }

        binding.btnVolver.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a la anterior (Home)
        }
    }
}
