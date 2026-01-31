package com.example.perpus.room

import androidx.room.Embedded
import androidx.room.Relation

data class BukuWithEksemplar(
    @Embedded val buku: Buku,
    @Relation(
        parentColumn = "idBuku",
        entityColumn = "idBuku"
    )
    val eksemplar: List<EksemplarBuku>
)
