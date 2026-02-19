import java.lang.Math.pow
import kotlin.math.PI
fun main(){
    try {
        println("Введите радиус окружности")
        var r:Double = readln()!!.toDouble()
        if(r <= 0){
            return println("Радиус окружности не может быть отрицательным или равным нулю")
        }
        var S:Double = PI * pow(r, 2.0)
        var C:Double = 2.0 * PI * r
        var roundedC:Double = "%.2f".format(C)
        println("Длина окружности: $C")
        println("Площадь круга: $S")
    } catch (e: NumberFormatException){
        println("Вводите только числа")
    }
}