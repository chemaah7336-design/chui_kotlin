fun main(){
    //OOP=object oriented programming
    //OOP=allows us to structure our code using classes and objects for better reusability and organization
    val myobject=person()
    myobject.eat()
    myobject.speak()



}
class person {
    //statew of class person
    var name="Joy"
    var age=19
    //method or function to class person
    fun speak(){
        println("The person $name can speak")
    }
    fun eat(){
        println("The person $name can eat and is $age years old")
    }
    fun yawn(){
        println("The person $name can yawn")
    }
}