import kotlin.random.Random

fun main() {
    val length = Random.nextInt(8, 17)
    val uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val lowercase = "abcdefghijklmnopqrstuvwxyz"
    val digits = "0123456789"
    val special = "!@#$%^&*"
    val allChars = uppercase + lowercase + digits + special

    var password = ""

    password += uppercase[Random.nextInt(uppercase.length)]
    password += lowercase[Random.nextInt(lowercase.length)]
    password += digits[Random.nextInt(digits.length)]
    password += special[Random.nextInt(special.length)]

    for (i in 4 until length) {
        password += allChars[Random.nextInt(allChars.length)]
    }

    password = password.toList().shuffled().joinToString("")

    println("Сгенерированный пароль: $password")
}