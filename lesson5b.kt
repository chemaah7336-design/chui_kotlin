fun main(){
    val myobject=Square()
    myobject.area()
    myobject.perimeter()

}

class Square{
    var width=5
    var length=5
    

    fun area(){
        var area=width*length
        println("The area of square is $area")

    }
    fun perimeter(){
        var perimeter=2*(length+width)
        println("The perimeter of square is $perimeter")
    }
}

