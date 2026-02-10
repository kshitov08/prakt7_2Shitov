import kotlin.math.pow
fun main() {
    try {
        println("Введите коэффициент a:")
        val a = readLine()!!.toDouble()
        println("Введите коэффициент b:")
        val b = readLine()!!.toDouble()
        println("Введите коэффициент c:")
        val c = readLine()!!.toDouble()
        println("Введите начало отрезка u:")
        val u = readLine()!!.toDouble()
        println("Введите конец отрезка v:")
        val v = readLine()!!.toDouble()

        if (u > v) {
            println("Ошибка: u должно быть ≤ v")
            return
        }

        val yU = a * Math.pow(u, 2.0) + b * u + c
        val yV = a * Math.pow(v, 2.0) + b * v + c

        var minValue = yU
        var maxValue = yU

        when
        {
            (yV < minValue) -> minValue = yV
            (yV > maxValue) -> maxValue = yV
        }

        if (a != 0.0) {
            val xVertex = -b / (2 * a)

            if (xVertex >= u && xVertex <= v) {
                val yVertex = a * Math.pow(xVertex,2.0) + b * xVertex + c

                when
                {
                    (yVertex < minValue) -> minValue = yVertex
                    (yVertex > maxValue) -> maxValue = yVertex
                }
            }
        }

        println("Минимальное значение на отрезке [$u, $v]: ${"%.4f".format(minValue)}")
        println("Максимальное значение на отрезке [$u, $v]: ${"%.4f".format(maxValue)}")
    }catch (e: NumberFormatException){
        println("Ошибка, неверный ввод данных")
    }
}