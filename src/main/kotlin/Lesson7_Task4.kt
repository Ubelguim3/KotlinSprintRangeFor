fun task4() {
    println("Сколько секунд должен длиться таймер?")
    val timerDuration = readln().toInt()
    for (seconds in timerDuration downTo 0) {
        val timerText = when {
            seconds % 10 == 1 -> "секунда"
            seconds % 10 == 2 || seconds % 10 == 3 -> "секунды"
            else -> "секунд"
        }
        println("Осталось $seconds $timerText")
        Thread.sleep(1000)
}
    println("Время вышло")
}
fun main() {
    task4()
}