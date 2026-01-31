package com.example.perpus.room

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class BukuWithPengarang(
    @Embedded val buku: Buku,
    @Relation(
        parentColumn = "idBuku",
        entityColumn = "idPengarang",
        associateBy = Junction(BukuPengarang::class)
    )
    val pengarang: List<Pengarang>
)
