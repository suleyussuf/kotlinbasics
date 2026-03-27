fun sule(){
    println("This is my first function")
}
fun main(args: Array<String>) {
    sule()
    student("Sule","Male",15,"Cybersecurity")
    student("Jane","Female",15,"DATAscience")
    student("Kimata","Female",43,"Cybersecurity")

}
fun student(name : String,Gender:String,age:Int,Course:String){
    println("Student Name $name, Student gender: $Gender","Age: $age, Course: $Course")
}
