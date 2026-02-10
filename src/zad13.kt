import kotlin.math.pow
import kotlin.math.E
fun main(){
    try {
        println("Введите координату x")
        var x: Double = readLine()!!.toDouble()
        println("Введите координату y")
        var y: Double = readLine()!!.toDouble()
        println("Выберите вариант плоскости (от а до е)")
        var vrnt:String = readLine()!!.toString()
        var inArea = when(vrnt){
            "а" -> {
                var d:Double = x * x + y * y
                y >= 0 && d >= 1.0 && d <= 4.0
            }
            "б" -> {
                x * x + y * y <= 1.0 && y <= x / 2
            }
            "в" -> {
                y <= 1 - x * x && x * x + Math.pow((y - 1), 2.0) <= 1.0
            }
            "г" -> {
                y >= 0 && x * x + y * y <= 1.0 && Math.pow((x - 0.3), 2.0) + y*y >= 0.09
            }
            "д" -> {
                x * x + y * y <= 1.0 && y >= x && y >= -x
            }
            "е" -> {
                y <= Math.pow(E, x) && y <= Math.pow(E, -x) && y >= x * x
            }
            else -> {
                println("Неверный вариант")
            }
        }
        if(inArea == true){
            println("Точка ($x, $y) принадлежит области $vrnt")
        }
        else{
            println("Точка ($x, $y) не принадлежит области $vrnt")
        }
    }catch (e: NumberFormatException){
        println("Ошибка, неверный ввод данных")
    }
}