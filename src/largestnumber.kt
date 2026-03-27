fun main(args: Array<String>) {
    println("Enter the first number:")
    val num = readln().toInt()
    println("Enter the second number:")
    val num2 = readln().toInt()
    println("Enter the third number:")
    val num3 = readln().toInt()

    if (num>num2 && num>num3){
        println("$num is greater than $num2 and $num3")
    }
    else if (num2>num && num2>num3){
        println("$num2 is greater than $num and $num3")
    }
    else if (num3>num2 && num3>num){
        println("$num3 is greater than $num2 and $num")

    }



}