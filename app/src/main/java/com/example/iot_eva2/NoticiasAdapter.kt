package com.ritur.eva3.noticiasapp

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ritur.eva3.noticiasapp.databinding.ItemNoticiaBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NoticiasAdapter(
    private var noticias: List<Noticia>,
    private val onNoticiaClicked: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiasAdapter.NoticiaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val binding = ItemNoticiaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoticiaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = noticias[position]
        holder.bind(noticia, onNoticiaClicked)
    }

    override fun getItemCount(): Int = noticias.size

    fun updateNoticias(newNoticias: List<Noticia>) {
        noticias = newNoticias
        notifyDataSetChanged()
    }

    class NoticiaViewHolder(private val binding: ItemNoticiaBinding) : RecyclerView.ViewHolder(binding.root) {
        private val firestore = FirebaseFirestore.getInstance()
        private val firebaseAuth = FirebaseAuth.getInstance()

        fun bind(noticia: Noticia, onNoticiaClicked: (Noticia) -> Unit) {
            binding.tvNoticiaTitulo.text = noticia.titulo
            binding.tvNoticiaAutor.text = noticia.autor
            binding.tvNoticiaResumen.text = noticia.resumen

            if (!noticia.imageUrl.isNullOrEmpty()) {
                binding.ivNoticiaImagen.visibility = View.VISIBLE
                Glide.with(itemView.context)
                    .load(noticia.imageUrl)
                    .into(binding.ivNoticiaImagen)
            } else {
                binding.ivNoticiaImagen.visibility = View.GONE
            }

            val currentUser = firebaseAuth.currentUser
            if (currentUser != null && currentUser.uid == noticia.creatorId) {
                binding.btnEdit.visibility = View.VISIBLE
                binding.btnDelete.visibility = View.VISIBLE
            } else {
                binding.btnEdit.visibility = View.GONE
                binding.btnDelete.visibility = View.GONE
            }

            itemView.setOnClickListener {
                onNoticiaClicked(noticia)
            }

            binding.btnDelete.setOnClickListener {
                showDeleteConfirmationDialog(noticia)
            }

            // --- SE IMPLEMENTA EL BOTÓN DE EDITAR ---
            binding.btnEdit.setOnClickListener {
                val intent = Intent(binding.root.context, EditarNoticiaActivity::class.java)
                intent.putExtra("noticia_a_editar", noticia)
                binding.root.context.startActivity(intent)
            }
        }

        private fun showDeleteConfirmationDialog(noticia: Noticia) {
            AlertDialog.Builder(binding.root.context)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Estás seguro de que quieres eliminar esta noticia?")
                .setPositiveButton("Eliminar") { _, _ ->
                    deleteNoticia(noticia)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        private fun deleteNoticia(noticia: Noticia) {
            noticia.id?.let {
                firestore.collection("noticias").document(it)
                    .delete()
                    .addOnSuccessListener {
                        Toast.makeText(binding.root.context, "Noticia eliminada", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(binding.root.context, "Error al eliminar: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            } ?: run {
                Toast.makeText(binding.root.context, "Error: ID de noticia no encontrado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
