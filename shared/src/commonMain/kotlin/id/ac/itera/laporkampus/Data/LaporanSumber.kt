package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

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

// Mengambil detail laporan menggunakan Dispatcher IO
suspend fun muatDetail(id: Int): Laporan {

    return withContext(Dispatchers.IO) {

        // Mengambil laporan pada dispatcher IO
        ambilLaporan(id)
    }
}

// Memantau perubahan status laporan
fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {

    // Status pertama
    emit(StatusLaporan.Baru)

    delay(1500)

    // Status kedua
    emit(StatusLaporan.Diproses("Pak Joko"))

    delay(2000)

    // Status ketiga
    emit(StatusLaporan.Selesai("Lampu proyektor diganti"))
}