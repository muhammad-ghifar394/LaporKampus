import id.ac.itera.laporkampus.model.*

fun main() {
    val semuaLaporan = listOf(
        Laporan(1, "Proyektor rusak", "GKU 1", null),
        Laporan(
            2, "AC rusak", "Gedung C", null,
            StatusLaporan.Diproses("Pak Joko")
        ),
        Laporan(
            3, "Lampu mati", "GKU 2", null,
            StatusLaporan.Selesai("Lampu diganti")
        ),
        Laporan(4, "Kursi rusak", "GKU 3", null)
    )

    val belumDitangani = semuaLaporan.filter {
        it.status is StatusLaporan.Baru
    }

    belumDitangani.forEach {
        println(it.ringkas())
        println(it.status.label())
    }
}
