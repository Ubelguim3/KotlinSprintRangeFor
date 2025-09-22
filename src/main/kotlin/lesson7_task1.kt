import kotlin.random.Random

fun generatePassword() {
    val alphabet: CharRange = 'a'..'z'
    val numbers: IntRange = 1..9
    val passwordSize = 6
    var defaultPassword = ""
    for (i in 0 until passwordSize) {
        if (i % 2 == 0) {
            defaultPassword += alphabet.random().toString()
        }
        else {
            defaultPassword += numbers.random().toString()
        }
    }
    println(defaultPassword)


}

fun main() {
    generatePassword()
}