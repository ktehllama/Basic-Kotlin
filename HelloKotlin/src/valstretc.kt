fun main() {
    // val is a constant
    val a = 5
    val b = true
    val c = "Hello world!"

    // var is variable
    var d = 3
    d = 6
    println(a*d)
    println(a)
    println(b)
    println(c)
    println(d)

    println("Enter your name:")
    val input_name = readln()
    println("Your name is $input_name")

    println("Enter a number:")
    val inputNum = readln()
    val inputAsInteger = inputNum.toInt()

    val isEven = inputAsInteger % 2 == 0
    println("Is $inputAsInteger even? $isEven")
}