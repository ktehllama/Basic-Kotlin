fun main() {
    println("Enter a string:")
    val input = readln()

    // if you have multiple params then you can put "param name = arg" to set that parameter specifically
    val reversed = reverseString(input)

    println(reversed)

    if (input == reversed) {
        println("Palindrome")
    }
}

// all functions go OUTSIDE "main"
// we pass a parameter name stringToReverse with type string and ": String" is the return type
// the = after the parameter is the default value if no argument is passed
fun reverseString(stringToReverse: String = "Hello"): String {
    val finalString = buildString {
        for(i in stringToReverse.lastIndex downTo 0) {
            append(stringToReverse[i])
        }
    }

    return finalString
}