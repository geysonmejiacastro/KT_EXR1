data class Laptop(val brand: String, val ramGB: Int)

fun Int.toLehmanGigabytes() = "$this GB (Lehman Standard)"

fun main() {
    val l1 = Laptop("Apple", 16)
    val l2 = Laptop("Dell", 8)

    println(l1.ramGB.toLehmanGigabytes())
    println(l2.ramGB.toLehmanGigabytes())
}