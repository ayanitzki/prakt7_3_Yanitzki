fun main(){
    println("Введите натуральное трехзначное число")
    var K:Int = readln()!!.toInt()
    var a:Int = K / 100
    var b:Int = K / 10 % 10
    var c:Int = K % 10
    var result = when (b - a == c - b){
        true -> println("Цифры образуют арифметическую прогрессию")
        false -> println("Цифры не образуют арифметическую прогрессию1")
    }
}