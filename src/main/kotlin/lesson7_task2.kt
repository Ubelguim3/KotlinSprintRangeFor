import kotlin.random.Random

fun task2() {
    while (true) {
        val codeMessage = Random.nextInt(1000, 10000)
        println("Ваш код авторизации: $codeMessage")
        println("Введите код:")
        val inputCode = readln().toInt()
        if (inputCode == codeMessage) {
            println("Добро пожаловать!")
            break
        } else {
            println("Код введен неверно, попробуйте заново")
        }
    }
}

fun main() {
    task2()
}