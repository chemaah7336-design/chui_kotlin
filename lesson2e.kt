 fun main(){
    // when statement-replaces if else
    val marks=103
    when(marks){
        in 0..30->println("Below Average")
        in 31..50->println("Average")
        in 51..70->println("Above Average")
        in 71..100->println("Passed")

        else->println("invalid marks")
    }
 var day=5
    when(day){
        1->println("Sunday")
        2->println("Monday")
        3->println("Tuesday")
        4->println("Wednesday")
        5->println("Thursday")
        6->println("Friday")
        7->println("Saturday")
        4->println("Thursday")
    }
}
    

 