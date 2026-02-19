import kotlin.math.sqrt
fun main(){
    try {
        println("Введите первую сторону треугольника")
        var a:Double = readln()!!.toDouble()
        println("Введите вторую сторону треугольника")
        var b:Double = readln()!!.toDouble()
        println("Введите третью сторону треугольника")
        var c:Double = readln()!!.toDouble()
        if(a <= 0 || b <= 0 || c <= 0){
            return println("Стороны треугольника не могут быть отрицательными или равными нулю")
        }
        var p:Double = (a + b + c) / 2
        var S:Double = sqrt(p * (p - a) * (p - b) * (p - c))
        println("Площадь треугольника: $S")
    } catch (e: NumberFormatException) {
        println("Вводите только числа")
    }
}