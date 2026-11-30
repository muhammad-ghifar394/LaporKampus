package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.model.*

fun main() {
    val laporan1 = Laporan(
        1, "Proyektor rusak", "GKU 1", null
    )

    val laporan2 = Laporan(
        2, "AC rusak", "Gedung C", "foto_ac.jpg"
    )

    println(laporan1.adaFoto())
    println(laporan2.adaFoto())
}