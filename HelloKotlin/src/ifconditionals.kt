fun main() {
    println("Enter a number:")
    val input = readln()
    val inputAsInteger = input.toIntOrNull()

    if (inputAsInteger != null) {
        val checkNum = if (inputAsInteger == 3) {
            "The number was 3"
        } else if (inputAsInteger > 3) {
            "Bigger than 3"
        } else "Number less than 3"
        println(checkNum)

        if (inputAsInteger % 2 == 0) { // If you put for example if (!isEven) then it will run only if NOT (like if x != True)
            println("The number is even")
        } else {
            println("The number is odd")
        }
    } else {
        println("Enter a valid number")
    }
}