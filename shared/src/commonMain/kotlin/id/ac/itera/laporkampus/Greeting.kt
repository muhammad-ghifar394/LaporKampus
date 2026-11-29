package id.ac.itera.laporkampus

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(
            nama = "Ghifar",
            nim = "124140091",
            platform = platform.name
        )
    }
}