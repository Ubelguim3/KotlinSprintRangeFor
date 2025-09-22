import kotlin.random.Random

fun generatePassword() {
    val smallAlphabet = ('a'..'z').toList()
    val bigAlphabet = ('A'..'Z').toList()
    val numbers = (1..9).toList()
    println("Введите длину желаемого пароля(Не менее 6 символов):")
    val passwordSize = readln().toInt()
    if (passwordSize < 6) {
        println("Длина пароля должна быть не менее 6 символов")
        return
    }
    val defaultPassword = mutableListOf<Char>()
    defaultPassword.add(smallAlphabet.random())
    defaultPassword.add(bigAlphabet.random())
    defaultPassword.add(numbers.toString().random())
    for (i in 4..passwordSize) {
        val randomNum = Random.nextInt(1, 4)
        when (randomNum) {
            1 -> defaultPassword.add(smallAlphabet.random())
            2 -> defaultPassword.add(bigAlphabet.random())
            3 -> defaultPassword.add(numbers.random().toString()[0])
        }
        defaultPassword.shuffle()
    }
    println("Ваш пароль: ${defaultPassword.joinToString("")}")
}

fun main() {
    generatePassword()
}