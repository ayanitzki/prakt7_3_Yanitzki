import java.lang.Math.pow
import kotlin.math.sqrt

fun main(){
    try {
        println("Введите число a")
        var a:Double = readln()!!.toDouble()
        println("Введите число b")
        var b:Double = readln()!!.toDouble()
        println("Введите число c")
        var c:Double = readln()!!.toDouble()
        var D:Double = pow(b, 2.0) - 4 * a * c
        when{
            D < 0 -> println("Корней нет")
            D == 0.0 -> {
                var t:Double = -b / (2 * a)
                var x1:Double = +sqrt(t)
                var x2:Double = -sqrt(t)
                println("Корни $x1 и $x2")
            }
            else -> {
                var t1:Double = (-b + sqrt(D)) / 2 * a
                var t2:Double = (-b - sqrt(D)) / 2 * a
                var x1:Double = +sqrt(t1)
                var x2:Double = -sqrt(t1)
                var x3:Double = +sqrt(t2)
                var x4:Double = -sqrt(t2)
                println("Корни $x1, $x2, $x3, $x4")
            }
        }
    } catch (e: NumberFormatException){
        println("Вводите только числа")
    }
}