//v.11
fun main(){
    println("Введите трехзначное число")
    var x=readln()!!.toInt()
    if(x/1000==0){
        var l=x%10
        if(x%2==0) println("Последняя цифра числа четная")
        else println("Последняя цифра числа не четная")
    }
    else println("Число не трехзначное")
}