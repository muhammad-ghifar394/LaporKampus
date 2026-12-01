package id.ac.itera.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() {

    // Menjalankan pengujian Coroutines
    jalankanLatihanCoroutines()

    // Menjalankan aplikasi LaporKampus
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "LaporKampus",
        ) {
            App()
        }
    }
}