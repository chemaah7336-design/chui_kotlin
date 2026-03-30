fun main(){
    //inheritance=is where the class child inherits from the parent class(supeclass )
    val obj=Dog()
    obj.eat()
    obj.bark()
}
 open class Animal{
    fun eat(){
        println("This animal can eat")
    }

}

class Dog:Animal(){
    fun bark(){
        println("The dog can is barking")
    }


}