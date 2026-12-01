package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.delay

// Mengambil satu laporan dengan simulasi waktu tunggu 1000 ms
suspend fun ambilLaporan(id: Int): Laporan {

    delay(1000)

    return Laporan(
        id = id,
        judul = "Proyektor mati",
        lokasi = "GKU 1 R201",
        fotoUrl = null
    )
}

// Mengambil riwayat laporan dengan waktu tunggu 1500 ms
suspend fun ambilRiwayat(id: Int): List<String> {

    delay(1500)

    return listOf(
        "Dikirim 08.10",
        "Diterima 08.40"
    )
}