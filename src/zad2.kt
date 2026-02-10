fun main()
{
    try {
        println("Введите значение x")
        val x = readLine()!!.toDouble()
        println("Введите значение y")
        val y = readLine()!!.toDouble()
        var z: Double = 0.0
        println("Введите по какому принципу выволнить(1-2)")
        var zad = readLine()!!.toInt()
        when (zad)
        {
            1 -> {
                when {
                    (x<0) -> z = Math.max(x, y)
                    (x>=0) -> z = Math.min(x, y)
                    }
                }
            2 -> {
                when {
                    (y<0) -> z = Math.max(Math.pow(x, 2.0), Math.pow(y, 2.0))
                    (y >=0) ->  z = Math.min(x, y)
                    }
                }
        }
        println("Ответ: $z")
    }
    catch (e:NumberFormatException){
        println("Ошибка, неверный ввод данных")
    }
}