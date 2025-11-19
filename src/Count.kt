fun main() {
    print("Введите число N: ")
    val n = readln().toInt()

    var number = n
    while (number >= 1) {
        println(number)
        number--
    }
}