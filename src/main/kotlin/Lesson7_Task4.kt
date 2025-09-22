fun task4() {
    println("Сколько секунд должен длиться таймер?")
    val timerDuration = readln().toInt()
    for (seconds in timerDuration downTo 0) {
        println("Осталось $seconds сек")
        Thread.sleep(1000)
}
    println("Время вышло")
}

fun main() {
    task4()
}