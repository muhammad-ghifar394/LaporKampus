package id.ac.itera.laporkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import id.ac.itera.laporkampus.ui.SapaanPelapor
import id.ac.itera.laporkampus.ui.TombolAksi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.LayarDaftar
import id.ac.itera.laporkampus.ui.BarisLokasi

import laporkampus.shared.generated.resources.Res
import laporkampus.shared.generated.resources.compose_multiplatform

@Composable
fun tampilkanSapaan() {
    SapaanPelapor("Rina")
}
@Composable
@Preview
fun App() {
    MaterialTheme {
        BarisLokasi(
            lokasi = "GKU 1 R201",
            waktu = "10 menit lalu"
        )
        val contoh = listOf(
            Laporan(
                1,
                "Proyektor mati",
                "GKU 1 R201",
                null
            ),
            Laporan(
                2,
                "AC mati",
                "GKU 2 R305",
                null,
                StatusLaporan.Diproses("Pak Joko")
            ),
            Laporan(
                3,
                "Keran bocor",
                "Perpustakaan",
                null,
                StatusLaporan.Selesai("Keran diganti")
            )
        )

        LayarDaftar(
            semua = contoh,
            susunan = Arrangement.Center
        )
    }
}