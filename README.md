# LaporKampus

LaporKampus adalah proyek latihan Kotlin Multiplatform dan Compose Multiplatform untuk mata kuliah Pengembangan Aplikasi Mobile.

## Pertemuan 1 - Kenalan dengan KMP dan Siapkan Alat

- Greeting menampilkan nama, NIM, dan nama platform.
- Informasi platform diperoleh melalui `expect fun getPlatform()` di `commonMain` dan implementasi `actual` pada Android, Desktop/JVM, dan iOS.
- UI awal menggunakan Compose Multiplatform pada `App.kt`.

## Pertemuan 2 - Model Data, Coroutines, dan Flow

- `Laporan` sebagai `data class`, termasuk `fotoUrl` nullable dan status awal `Baru`.
- `StatusLaporan` sebagai `sealed class` dengan status `Baru`, `Diproses`, `Selesai`, dan `Ditolak`.
- Extension `label()`, `ringkas()`, dan `adaFoto()`.
- Sumber laporan dengan `ambilLaporan`, `ambilRiwayat`, `muatDetail` menggunakan `withContext(Dispatchers.IO)`, dan `pantauStatus`.
- Demonstrasi coroutine paralel dan berurutan, `async/await`, Flow yang dikoleksi dua kali, serta urutan operator `map` dan `filter`.
- `SumberLaporanPalsu` yang memancarkan tiga perubahan status laporan dengan `copy(status = ...)`.

> Hands-on pada `02 Hands-on`, latihan pada `00 Kotlin Dasar`, News Feed Simulator, serta checkpoint `PAM_KELOMPOK` merupakan tugas terpisah dan tidak dimasukkan ke proyek LaporKampus ini.

## Membuka proyek

1. Ekstrak ZIP proyek.
2. Buka Android Studio.
3. Pilih **File → Open**, lalu pilih folder `LaporKampus` yang berisi `settings.gradle.kts`.
4. Tunggu Gradle Sync selesai.

## Menjalankan aplikasi

- Android: pilih konfigurasi `androidApp`, pilih emulator/perangkat, lalu tekan Run.
- Desktop: jalankan task Gradle `:desktopApp:run`.

## Menjalankan demonstrasi konsol Pertemuan 2

Buka `desktopApp/src/main/kotlin/id/ac/itera/laporkampus/P2ConsoleDemo.kt`, kemudian jalankan fungsi `main()` melalui ikon Run di Android Studio. Demo konsol dipisahkan dari `main()` aplikasi Desktop agar aplikasi tidak tertahan oleh simulasi delay setiap kali dibuka.

## Pemeriksaan kompilasi

```powershell
.\gradlew.bat :shared:compileKotlinMetadata
.\gradlew.bat :desktopApp:compileKotlin
```

Untuk membangun APK debug Android:

```powershell
.\gradlew.bat :androidApp:assembleDebug
```

Target iOS membutuhkan macOS dan Xcode untuk dijalankan.
