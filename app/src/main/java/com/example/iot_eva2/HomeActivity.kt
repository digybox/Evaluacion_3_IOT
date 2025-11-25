package com.ritur.eva3.noticiasapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.ritur.eva3.noticiasapp.databinding.ActivityHomeBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private lateinit var noticiasAdapter: NoticiasAdapter
    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)

        setupRecyclerView()
        loadNoticias()

        binding.fabAddNoticia.setOnClickListener {
            startActivity(Intent(this, AgregarNoticiaActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            firebaseAuth.signOut()
            googleSignInClient.signOut().addOnCompleteListener {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        // --- LÓGICA DEL BOTÓN DE LIMPIEZA ---
        binding.btnCleanup.setOnClickListener {
            limpiarNoticiasAntiguas()
        }
    }

    private fun setupRecyclerView() {
        noticiasAdapter = NoticiasAdapter(emptyList()) { noticia ->
            val intent = Intent(this, DetalleNoticiaActivity::class.java)
            intent.putExtra("noticia", noticia)
            startActivity(intent)
        }
        binding.rvNoticias.adapter = noticiasAdapter
    }

    private fun loadNoticias() {
        binding.progressBar.visibility = View.VISIBLE
        firestore.collection("noticias").orderBy("titulo", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Toast.makeText(this, "Error al cargar noticias: ${e.message}", Toast.LENGTH_SHORT).show()
                    binding.progressBar.visibility = View.GONE
                    return@addSnapshotListener
                }

                val noticiasList = snapshots!!.map { document ->
                    val noticia = document.toObject(Noticia::class.java)
                    noticia.id = document.id
                    noticia
                }
                noticiasAdapter.updateNoticias(noticiasList)
                binding.progressBar.visibility = View.GONE
            }
    }

    private fun limpiarNoticiasAntiguas() {
        firestore.collection("noticias")
            .whereEqualTo("creatorId", null) // Busca documentos donde creatorId NO exista
            .get()
            .addOnSuccessListener { documents ->
                if (documents.isEmpty) {
                    Toast.makeText(this, "No hay noticias antiguas que limpiar", Toast.LENGTH_SHORT).show()
                    return@addOnSuccessListener
                }

                val batch = firestore.batch()
                for (document in documents) {
                    batch.delete(document.reference)
                }

                batch.commit().addOnSuccessListener {
                    Toast.makeText(this, "Se han eliminado ${documents.size()} noticias antiguas", Toast.LENGTH_SHORT).show()
                }.addOnFailureListener { e ->
                    Toast.makeText(this, "Error al limpiar noticias: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al buscar noticias antiguas: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
