fun task3() {
    println("Введите любое целое число:")
    val userNumber = readln().toInt()
    if (userNumber >= 0) {
        for (i in 0 .. userNumber step 2) {
            println(i)
        }
    }
    else {
        println("Введите положительное число")
    }
}

fun main() {
    task3()
}