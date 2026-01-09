fun main() {
    println("Enter a number:")
    val input = readln()
    val inputAsInteger = input.toIntOrNull()

    if (inputAsInteger != null) {
        // the "when" checks from top to bottom and the first case to match is run and all others are not
        val checkifthreeorfive = when(inputAsInteger) {
            null -> "Number is null" // print when null
            3 -> "The number is three"
            5 -> "The number is five"
            in 5..10 -> "Number is between 5 and 10" // check if number is in range x to y (in 10..15)
            else -> "The number is not three or five or in range five to ten"
        }
        println(checkifthreeorfive)

        val isEvenOrBiggerThanTwenty = when {
            inputAsInteger % 2 == 0 -> "Number is even"
            inputAsInteger > 20 -> "Number is bigger than 20 and odd"
            else -> "Number is odd and less than 20"
        }
        println(isEvenOrBiggerThanTwenty)
    } else {
        println("Enter a valid number")
    }
}