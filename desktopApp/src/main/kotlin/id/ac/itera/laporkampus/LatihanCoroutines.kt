package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import id.ac.itera.laporkampus.data.muatDetail
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.label
import id.ac.itera.laporkampus.model.ringkas
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun jalankanLatihanCoroutines() = runBlocking {
    println("=== PROSES BERSAMAAN ===")

    val waktuBersamaan = measureTimeMillis {
        val laporanDeferred = async { ambilLaporan(7) }
        val riwayatDeferred = async { ambilRiwayat(7) }

        val laporan = laporanDeferred.await()
        val riwayat = riwayatDeferred.await()

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }
    println("Waktu bersamaan: $waktuBersamaan ms")

    println("\n=== PROSES BERURUTAN ===")

    val waktuBerurutan = measureTimeMillis {
        val laporan = ambilLaporan(7)
        val riwayat = ambilRiwayat(7)

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }
    println("Waktu berurutan: $waktuBerurutan ms")
}

private suspend fun ambilRiwayatContoh(): List<String> {
    delay(800)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

fun jalankanNomorDua() = runBlocking {
    println("\n=== ASYNC LANGSUNG AWAIT ===")

    val waktu = measureTimeMillis {
        val laporan = async { ambilLaporan(7) }.await()
        val riwayat = async { ambilRiwayatContoh() }.await()

        println("Judul: ${laporan.judul}")
        println("Riwayat: $riwayat")
    }
    println("Total waktu: $waktu ms")
}

fun jalankanMuatDetail() = runBlocking {
    println("\n=== MUAT DETAIL DENGAN DISPATCHER IO ===")
    val laporan = muatDetail(7)
    println(laporan.ringkas())
}

fun jalankanFlowDuaKali() = runBlocking {
    val aliran = pantauStatus(7)

    println("\n=== COLLECT PERTAMA ===")
    val waktu = measureTimeMillis {
        aliran.collect { status -> println(status.label()) }

        println("\n=== COLLECT KEDUA ===")
        aliran.collect { status -> println(status.label()) }
    }

    println("Total waktu dua collect: $waktu ms")
}

fun jalankanFlowFilterMap() = runBlocking {
    println("\n=== FLOW FILTER DAN MAP ===")

    pantauStatus(7)
        .map { status -> status.label() }
        .filter { label -> label != "Menunggu petugas" }
        .onEach { label -> println("Log: $label") }
        .collect { label -> println("Notifikasi: $label") }
}

fun jalankanSumberLaporanPalsu() = runBlocking {
    println("\n=== SUMBER LAPORAN PALSU ===")

    SumberLaporanPalsu().pantau(7).collect { laporan ->
        println("${laporan.ringkas()} - ${laporan.status.label()}")
    }
}
