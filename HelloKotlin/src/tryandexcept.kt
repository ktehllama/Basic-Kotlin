fun main() {
    println("Enter a number:")
    val input = readln()
    val inputAsInteger = try {
        input.toInt()
    } catch (e: NumberFormatException) { // use e: Exception to catch all exceptions
        0
    } // You can use "finally" to make sure anything else needs to be run even if catch wasn't run
    // throw Exception("Hell nah stop right there")

    val output = when(inputAsInteger) {
        3 -> "Number is 3"
        5 -> "Number is 5"
        in 6..10 -> "Number is between 6 and 10"
        else -> "No idea bro"
    }
    println(output)
}