package com.example.perpus.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "eksemplar_buku",
    foreignKeys = [
        ForeignKey(
            entity = Buku::class,
            parentColumns = ["idBuku"],
            childColumns = ["idBuku"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class EksemplarBuku(
    @PrimaryKey(autoGenerate = true)
    val idEksemplar: Int = 0,
    val idBuku: Int,
    val status: String // tersedia / dipinjam
)
