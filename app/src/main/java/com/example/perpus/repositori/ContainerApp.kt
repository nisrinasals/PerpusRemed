package com.example.perpus.repositori

import android.app.Application
import android.content.Context
import com.example.perpus.room.DatabasePerpus

interface ContainerApp {
    val repositoriBuku: RepositoriBuku
    val repositoriKategori: RepositoriKategori
    val repositoriPengarang: RepositoriPengarang
}

class ContainerDataApp(private val context: Context): ContainerApp {
    override val repositoriBuku: RepositoriBuku by lazy{
        OfflineRepositoriBuku(
            DatabasePerpus.getDatabase(context).bukuDao(),
            DatabasePerpus.getDatabase(context).eksemplarBukuDao()
        )
    }

    override val repositoriKategori: RepositoriKategori by lazy{
        OfflineRepositoriKategori(
            DatabasePerpus.getDatabase(context).kategoriDao()
        )
    }

    override val repositoriPengarang: RepositoriPengarang by lazy{
        OfflineRepositoriPengarang(
            DatabasePerpus.getDatabase(context).pengarangDao(),
            DatabasePerpus.getDatabase(context).bukuPengarangDao()
        )
    }
}

class AplikasiPerpus : Application(){
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}
