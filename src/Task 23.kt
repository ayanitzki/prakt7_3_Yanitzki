import kotlin.math.abs
fun main(){
    try {
        println("Введите координаты точки по оси x")
        var x = readln()!!.toDouble()
        println("Введите координаты точки по оси y")
        var y = readln()!!.toDouble()
        println("Выберите вариант закрашенной области от а до г")
        var variant = readln()!!.toString()
        var result = when(variant){
            "а" -> (y <= x / 3 + 1) && (y <= -x + 1) && (y >= x - 1) && (y >= -x / 3 - 1)
            "б" -> (x >= -1 && x <= 1) && (y >= -2 && y <= 2 - 2 * abs(x))
            "в" -> (x >= -1 && x <= 1 && y >= 0 && y <= 2) || (x * x + y * y <= 1 && y <= 0)
            "г" -> (y <= -x + 1) && (y >= 2 * x - 2) && (y >= -x - 2) && (y <= 0.5 * x + 1)
            else -> println("Такого варианта нет")
        }
        when(result){
            true -> println("Точка $x, $y принадлежит закрашенной области")
            false -> println("Точка $x, $y не принадлежит закрашенной области")
        }
    } catch (e: NumberFormatException){
        println("Вводите только числа")
    }
}