sealed class EnrollmentStatus

data class Success(val courseCode: String) : EnrollmentStatus()
data class Error(val message: String) : EnrollmentStatus()
object Loading : EnrollmentStatus()

fun printStatus(status: EnrollmentStatus) {
    when (status) {
        is Success -> println("Enrolled in ${status.courseCode}")
        is Error -> println("Error: ${status.message}")
        Loading -> println("Loading...")
    }
}

fun main() {
    printStatus(Success("CS101"))
    printStatus(Error("Course is full"))
}