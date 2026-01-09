fun main() {
    println("Enter a number:")
    val input = readln()
    val inputAsInteger = input.toIntOrNull() ?: 0// if it cant be turned into an int it will turn into null
    // If it is equal to null then ?: will return the value it is given as the default value
    // ?. makes it so if you have for example an .inc() function that increments the number by one, but you don't want it to crash if its null, then the question mark in-front of the dot will make sure it only runs if it's not null

    // inputAsInteger!! (!!) used for variables that could be nonexistent (null) and crash here instead but use is discouraged
    val isEven = inputAsInteger % 2 == 0
    println("Is $inputAsInteger even?")
}
