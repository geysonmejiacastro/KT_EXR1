fun main() {
    val studentName: String = "Geyson"
    val middleName: String? = null

    val displayMiddleName = middleName ?: "No Middle Name"

    println("Welcome, $studentName $displayMiddleName!")
}