fun main() {
    println("Приложение, с помощью которого пользователь, введя целое число n и основание степени x узнает, существует ли целочисленный показатель степени y для которого выполняется равенство xy = n")
    println("Введите целое число n: ")
    val n = readlnOrNull()?.toIntOrNull()?: 0
    println("Введите основание степени x: ")
    val x = readlnOrNull()?.toIntOrNull()?: 0
    if (n <= 0 || x <= 0){
        println("Ошибка: числа должны ыть положительными!!")
        return
    }
    var y = 0
    var result = 1
    var found = false
    while (result <= n){
        if (result == n){
            found = true
            break
        }
        y++
        result = 1
        for (i in 1..y){
            result *= x
        }
    }
    if (found){
        println("Целочисленный показатель существует: y = $y")
    } else{
        println("Целочисленный показатель не существует")
    }
}