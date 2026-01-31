package com.example.perpus.repositori

import com.example.perpus.room.Buku
import com.example.perpus.room.BukuDao
import com.example.perpus.room.EksemplarBukuDao
import kotlinx.coroutines.flow.Flow

interface RepositoriBuku {

    fun getAllBukuStream(): Flow<List<Buku>>

    suspend fun getBukuById(id: Int): Buku?

    suspend fun insertBuku(buku: Buku)

    suspend fun updateBuku(buku: Buku)

    suspend fun softDeleteBuku(buku: Buku)

    suspend fun bolehHapusBuku(idBuku: Int): Boolean
}

class OfflineRepositoriBuku(
    private val bukuDao: BukuDao,
    private val eksemplarDao: EksemplarBukuDao
) : RepositoriBuku {

    override fun getAllBukuStream(): Flow<List<Buku>> =
        bukuDao.getAllBuku()

    override suspend fun getBukuById(id: Int): Buku? =
        bukuDao.getBukuById(id)

    override suspend fun insertBuku(buku: Buku) =
        bukuDao.insert(buku)

    override suspend fun updateBuku(buku: Buku) =
        bukuDao.update(buku)

    override suspend fun softDeleteBuku(buku: Buku) =
        bukuDao.update(buku.copy(isDeleted = true))

    override suspend fun bolehHapusBuku(idBuku: Int): Boolean =
        eksemplarDao.countDipinjam(idBuku) == 0
}
