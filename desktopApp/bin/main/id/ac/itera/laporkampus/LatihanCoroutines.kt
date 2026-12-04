package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import kotlinx.coroutines.delay
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.collect
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.label

import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach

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

// Simulasi pengambilan riwayat selama 800 ms
private suspend fun ambilRiwayatContoh(): List<String> {

    delay(800)

    return listOf(
        "Dikirim 08.10",
        "Diterima 08.40"
    )
}

fun jalankanNomorDua() = runBlocking {

    println("\n=== ASYNC SATU BARIS ===")

    val waktu = measureTimeMillis {

        // Async langsung ditunggu menggunakan await()
        val laporan = async {
            ambilLaporan(7)
        }.await()

        // Proses kedua baru dimulai setelah proses pertama selesai
        val riwayat = async {
            ambilRiwayatContoh()
        }.await()

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }

    println("Total waktu: $waktu ms")
}

// Menguji Flow dengan collect dua kali
fun jalankanFlowDuaKali() = runBlocking {

    // Membuat satu objek Flow
    val aliran = pantauStatus(7)
        .map { it.label() }
        .filter { it != "Menunggu petugas" }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }

    println("\n=== PENGUJIAN FLOW ===")

    // Mengukur total waktu kedua collect
    val waktu = measureTimeMillis {

        // Collect pertama
        println("\n--- COLLECT PERTAMA ---")

        aliran.collect { status ->
            println(status.label())
        }

        // Collect kedua
        println("\n--- COLLECT KEDUA ---")

        aliran.collect { status ->
            println(status.label())
        }
    }

    println("\nTotal waktu: $waktu ms")
}