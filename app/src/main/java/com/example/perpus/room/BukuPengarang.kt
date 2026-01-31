package com.example.perpus.room

import androidx.room.Entity

@Entity(
    tableName = "buku_pengarang",
    primaryKeys = ["idBuku", "idPengarang"]
)
data class BukuPengarang(
    val idBuku: Int,
    val idPengarang: Int
)
