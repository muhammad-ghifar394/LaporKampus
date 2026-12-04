package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.adaFoto

fun jalankanLatihanNullSafety() {
    val laporanTanpaFoto = Laporan(
        id = 1,
        judul = "Proyektor rusak",
        lokasi = "GKU 1",
        fotoUrl = null
    )

    val laporanDenganFoto = Laporan(
        id = 2,
        judul = "AC rusak",
        lokasi = "Gedung C",
        fotoUrl = "foto_ac.jpg"
    )

    println("Laporan 1 memiliki foto: ${laporanTanpaFoto.adaFoto()}")
    println("Laporan 2 memiliki foto: ${laporanDenganFoto.adaFoto()}")
}
