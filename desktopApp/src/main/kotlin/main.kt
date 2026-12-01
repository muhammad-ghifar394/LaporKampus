package id.ac.itera.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() {

    jalankanLatihanCoroutines()

    jalankanNomorDua()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "LaporKampus"
        ) {
            App()
        }
    }
}