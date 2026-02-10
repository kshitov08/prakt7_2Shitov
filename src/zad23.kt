import kotlin.math.pow

fun main() {
    try {
        println("Введите координату x0")
        var x0: Double = readLine()!!.toDouble()
        println("Введите координату y0")
        var y0: Double = readLine()!!.toDouble()
        println("Введите координату x1")
        var x1: Double = readLine()!!.toDouble()
        println("Введите координату y1")
        var y1: Double = readLine()!!.toDouble()
        println("Введите координату x2")
        var x2: Double = readLine()!!.toDouble()
        println("Введите координату y2")
        var y2: Double = readLine()!!.toDouble()
        val r: Double = Math.pow(x1, 2.0) + Math.pow(y1, 2.0)
        val R: Double = Math.pow(x2, 2.0) + Math.pow(y2, 2.0)
        when {
            (r >= R) -> println("Ошибка: r должен быть < R")
            else -> {
                var dist: Double = Math.pow(x0, 2.0) + Math.pow(y0, 2.0)
                when {
                    (dist >= r) && (dist <= R) -> println("Точка попадает в кольцо")
                    else -> println("Точка не попадает в кольцо")
                }
            }
        }
    }catch (e: NumberFormatException){
        println("Ошибка, неверный ввод данных")
    }
}