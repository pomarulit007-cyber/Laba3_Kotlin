import kotlin.random.Random

fun main() {
    val days = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
    val temperatures = mutableListOf<Int>()
    for (day in days) {
        val temp = Random.nextInt(-10, 31)
        temperatures.add(temp)
        println("$day: $temp°C")
    }
    println("\nДни с температурой ниже нуля:")
    for (i in days.indices) {
        if (temperatures[i] < 0) {
            println("${days[i]}: ${temperatures[i]}°C")
        }
    }
}