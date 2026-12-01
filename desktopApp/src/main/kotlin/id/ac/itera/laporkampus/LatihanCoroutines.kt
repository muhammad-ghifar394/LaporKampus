package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun jalankanLatihanCoroutines() = runBlocking {

    // ==================================
    // 1. PENGAMBILAN DATA BERSAMAAN
    // ==================================

    println("=== PROSES BERSAMAAN ===")

    val waktuBersamaan = measureTimeMillis {

        // Memulai pengambilan laporan
        val laporanDeferred = async {
            ambilLaporan(7)
        }

        // Memulai pengambilan riwayat
        val riwayatDeferred = async {
            ambilRiwayat(7)
        }

        // Mengambil hasil kedua proses
        val laporan = laporanDeferred.await()
        val riwayat = riwayatDeferred.await()

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }

    println("Waktu bersamaan: $waktuBersamaan ms")


    // ==================================
    // 2. PENGAMBILAN DATA BERURUTAN
    // ==================================

    println("\n=== PROSES BERURUTAN ===")

    val waktuBerurutan = measureTimeMillis {

        // Mengambil laporan terlebih dahulu
        val laporan = ambilLaporan(7)

        // Setelah selesai, mengambil riwayat
        val riwayat = ambilRiwayat(7)

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }

    println("Waktu berurutan: $waktuBerurutan ms")
}