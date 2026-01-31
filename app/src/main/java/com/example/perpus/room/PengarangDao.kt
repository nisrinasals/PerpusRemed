package com.example.perpus.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PengarangDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(pengarang: Pengarang)

    @Query("SELECT * FROM pengarang")
    fun getAllPengarang(): Flow<List<Pengarang>>
}
