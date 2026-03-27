open class Mzazi{
    val dad="Like watching news"
    val mum="Like going shopping"
}
class Boy:Mzazi(){
    fun boys(){
        println("Boy $dad")
    }
}
class Girl:Mzazi(){
    fun girls(){
        println("Girl $mum")
    }

}

fun main(args: Array<String>) {
    val boy1 = Boy()
    boy1.boys()
    val girl1 = Girl()
    girl1.girls()

}
