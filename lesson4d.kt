fun main(){
    addNumber(40,70)
    subtraction(1000,500)
    multiple(50,30)
    division(20,5)
    modulus(500,50)

}

fun addNumber(num1:Int,num2:Int){
    val addition=num1+num2
    println("the sum is:$addition")

}
fun subtraction(number1:Int,number2:Int){
    val subtraction=number1-number2
    println("the subtraction is:$subtraction")
}
fun multiple(numb1:Int,numb2:Int){
    val multiplication=numb1*numb2
    println("the multiplication is:$multiplication")
}
fun division(numm1:Int,numm2:Int){
    val division=numm1/numm2
    println("the division is:$division")
}
fun modulus(nom1:Int,nom2:Int){
    val modulus=nom1%nom2
    println("the module is:$modulus")
}