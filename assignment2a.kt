fun main(){
    val points=1008
    if(points>=0 && points<=100){
        println("you do not qualify")
    }
    else if(points>=101 && points<=400){
        println("you win a smartphone")
    }
    else if(points>=401 && points<=1000){
        println("you win a laptop")
    }
    else if(points>=1000){
        println("you win a trip yo canada")
    }
    else{
        println("the points input cannot be negative")
    }

}