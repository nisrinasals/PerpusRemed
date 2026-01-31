package com.example.perpus.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface BukuPengarangDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(relasi: BukuPengarang)

    @Query("DELETE FROM buku_pengarang WHERE idBuku = :idBuku")
    suspend fun deleteByBuku(idBuku: Int)
}
