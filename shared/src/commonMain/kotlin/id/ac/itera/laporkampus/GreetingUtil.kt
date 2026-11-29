package id.ac.itera.laporkampus

fun sayHello(
    nama: String,
    nim: String,
    platform: String
): String {
    return """
        Halo, $nama!
        NIM: $nim
        Platform: $platform
    """.trimIndent()
}