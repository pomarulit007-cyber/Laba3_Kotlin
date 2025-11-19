import kotlin.random.Random

fun main() {
    val otziv = listOf("Ты крутой!", "Хорошая работа!", "Отлично!", "Молодец!", "Превосходно!")
    print("Введите ваше имя: ")
    val name = readln()
    print("Ваш любимый цвет: ")
    val answer1 = readln()
    print("Ваше хобби: ")
    val answer2 = readln()
    print("Ваша мечта: ")
    val answer3 = readln()
    println("\n--- Результаты опроса ---")
    println("Имя: $name")
    println("Ответы: $answer1, $answer2, $answer3")
    println("Отзыв: ${otziv[Random.nextInt(otziv.size)]}")
}