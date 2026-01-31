package com.example.perpus.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Buku::class, Pengarang::class, Kategori::class],
    version = 1,
    exportSchema = false
)
abstract class DatabasePerpus : RoomDatabase() {
    abstract fun bukuDao(): BukuDao
    abstract fun pengarangDao(): PengarangDao
    abstract fun kategoriDao(): KategoriDao
    abstract fun eksemplarBukuDao(): EksemplarBukuDao
    abstract fun bukuPengarangDao(): BukuPengarangDao


    companion object {
        @Volatile
        private var Instance: DatabasePerpus? = null

        fun getDatabase(context: Context): DatabasePerpus {
            return(Instance?: synchronized(this){
                Room.databaseBuilder(
                    context,
                    DatabasePerpus::class.java,
                    "perpus_database"
                ).build().also { Instance = it }
            })
        }
    }
}