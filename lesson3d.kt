fun main(){
    //array is a data structure used to store multiple values in a single variable/collection of items
    var planets=arrayOf("mercury","venus","earth","mars","jupiter","saturn","uranus","neptune")
        println(planets.joinToString())
        
        for(planets in planets){
            println(planets)
        }
    val cars=listOf("Toyota","Honda","Ford","BMW","Nissan","Kia","Mercedes")
    println(cars.joinToString())
    for(car in cars){
        println(car)
    }

}