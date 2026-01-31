package com.example.perpus.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(kategori: Kategori)

    @Update
    suspend fun update(kategori: Kategori)

    @Query("SELECT * FROM kategori WHERE parentId IS NULL AND isDeleted = 0")
    fun getRootKategori(): Flow<List<Kategori>>

    @Query("SELECT * FROM kategori WHERE parentId = :parentId AND isDeleted = 0")
    suspend fun getSubKategori(parentId: Int): List<Kategori>

    @Query("SELECT * FROM kategori WHERE idKategori = :id")
    suspend fun getById(id: Int): Kategori?
}
