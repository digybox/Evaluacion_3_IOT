package com.ritur.eva3.noticiasapp

import android.os.Parcelable
import com.google.firebase.firestore.Exclude
import kotlinx.parcelize.Parcelize

@Parcelize
data class Noticia(
    @get:Exclude var id: String? = null,
    val titulo: String? = null,
    val resumen: String? = null,
    val contenido: String? = null,
    val autor: String? = null,
    val imageUrl: String? = null,
    val creatorId: String? = null // ID del usuario creador
) : Parcelable
