package com.example.perpus.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EksemplarBukuDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(eksemplar: EksemplarBuku)

    @Query("SELECT * FROM eksemplar_buku WHERE idBuku = :idBuku")
    suspend fun getEksemplarByBuku(idBuku: Int): List<EksemplarBuku>

    @Query("""
        SELECT COUNT(*) FROM eksemplar_buku 
        WHERE idBuku = :idBuku AND status = 'dipinjam'
    """)
    suspend fun countDipinjam(idBuku: Int): Int
}
