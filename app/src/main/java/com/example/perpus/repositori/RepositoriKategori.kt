package com.example.perpus.repositori

import androidx.room.Transaction
import com.example.perpus.room.Kategori
import com.example.perpus.room.KategoriDao

import kotlinx.coroutines.flow.Flow

interface RepositoriKategori {

    fun getRootKategoriStream(): Flow<List<Kategori>>

    suspend fun getKategoriById(id: Int): Kategori?

    suspend fun insertKategori(kategori: Kategori)

    suspend fun updateKategori(kategori: Kategori)

    suspend fun hapusKategoriDenganValidasi(
        kategori: Kategori,
        adaBukuDipinjam: Boolean
    )
}

class OfflineRepositoriKategori(
    private val kategoriDao: KategoriDao
) : RepositoriKategori {

    override fun getRootKategoriStream(): Flow<List<Kategori>> =
        kategoriDao.getRootKategori()

    override suspend fun getKategoriById(id: Int): Kategori? =
        kategoriDao.getById(id)

    override suspend fun insertKategori(kategori: Kategori) =
        kategoriDao.insert(kategori)

    override suspend fun updateKategori(kategori: Kategori) =
        kategoriDao.update(kategori)

    @Transaction
    override suspend fun hapusKategoriDenganValidasi(
        kategori: Kategori,
        adaBukuDipinjam: Boolean
    ) {
        if (adaBukuDipinjam) {
            throw IllegalStateException("Rollback otomatis")
        } else {
            kategoriDao.update(kategori.copy(isDeleted = true))
        }
    }
}
