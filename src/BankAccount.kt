import kotlin.random.Random

fun main() {
    var balance = Random.nextInt(100, 1001)
    var day = 1

    println("Начальный баланс: $balance руб.")

    while (balance > 0) {
        val withdrawal = Random.nextInt(10, 101)
        if (withdrawal > balance) {
            println("День $day: снятие $balance руб. (остаток: 0 руб.)")
            balance = 0
        } else {
            balance -= withdrawal
            println("День $day: снятие $withdrawal руб. (остаток: $balance руб.)")
        }
        day++
    }

    println("Деньги закончились!")
}