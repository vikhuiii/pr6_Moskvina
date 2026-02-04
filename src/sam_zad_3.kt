//v.6
fun main(){
    println("Введите сумму денег 1 сестры")
    var s1=readln()!!.toInt()
    println("Введите сумму денег 2 сестры")
    var s2=readln()!!.toInt()
    if (s1!=s2){
    var res=when{
        s1>s2->(s1-s2)/2
        else->(s2-s1)/2
    }
        println("Сестра должна отдать второй $res монет")
    }
    else println("У сестер одинаково денег")
}