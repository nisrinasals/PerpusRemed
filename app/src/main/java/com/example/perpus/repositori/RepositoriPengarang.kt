package com.example.perpus.repositori

import com.example.perpus.room.BukuPengarang
import com.example.perpus.room.BukuPengarangDao
import com.example.perpus.room.Pengarang
import com.example.perpus.room.PengarangDao
import kotlinx.coroutines.flow.Flow

interface RepositoriPengarang {

    fun getAllPengarangStream(): Flow<List<Pengarang>>

    suspend fun insertPengarang(pengarang: Pengarang)

    suspend fun hubungkanBukuPengarang(
        idBuku: Int,
        idPengarang: Int
    )
}

class OfflineRepositoriPengarang(
    private val pengarangDao: PengarangDao,
    private val bukuPengarangDao: BukuPengarangDao
) : RepositoriPengarang {

    override fun getAllPengarangStream(): Flow<List<Pengarang>> =
        pengarangDao.getAllPengarang()

    override suspend fun insertPengarang(pengarang: Pengarang) =
        pengarangDao.insert(pengarang)

    override suspend fun hubungkanBukuPengarang(
        idBuku: Int,
        idPengarang: Int
    ) =
        bukuPengarangDao.insert(
            BukuPengarang(idBuku, idPengarang)
        )
}
