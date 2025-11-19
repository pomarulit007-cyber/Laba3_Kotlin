fun main() {
    print("Введите строку: ")
    val input = readln()
    val vowels = "aeiouyаеёиоуыэюя"
    var count = 0

    for (char in input.lowercase()) {
        if (char in vowels) {
            count++
        }
    }

    println("Количество гласных букв: $count")
}