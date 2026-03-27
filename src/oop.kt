class Person(val names : String,var age : Int){
    fun introduce(){
        println("Hi,my name is ${names} and I am $age years old")
    }

}

fun main(args: Array<String>) {
    val myobj=Person(names="Suleiman Yussuf",age=29)
    myobj.introduce()
    val myobj2 = Person(names="Zamzam Yussuf",age=16)
    myobj2.introduce()

}