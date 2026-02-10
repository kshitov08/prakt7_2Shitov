import kotlin.math.pow

fun main() {
    try {
        println("Введите x1:")
        val x1 = readLine()!!.toDouble()
        println("Введите y1:")
        val y1 = readLine()!!.toDouble()
        println("Введите x2:")
        val x2 = readLine()!!.toDouble()
        println("Введите y2:")
        val y2 = readLine()!!.toDouble()
        println("Введите радиус R:")
        val R = readLine()!!.toDouble()

        val inUpperHalf1 = y1 >= 0
        val inCircle1 = x1 * x1 + y1 * y1 <= R * R
        val result1 = inUpperHalf1 && inCircle1

        val inUpperHalf2 = y2 >= 0
        val inCircle2 = x2 * x2 + y2 * y2 <= R * R
        val result2 = inUpperHalf2 && inCircle2

        val otvet = result1 && result2
        when (otvet) {
            true -> println("Обе точки находятся внутри верхнего полукруга радиуса $R")
            else -> {
                println("Точки не находятся внутри верхнего полукруга")
            }
        }
    }catch (e: NumberFormatException){
        println("Ошибка, неверный ввод данных")
    }
}
