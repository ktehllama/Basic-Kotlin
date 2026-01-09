fun main() {
    println("Amount of numbers:")
    val amountOfNumbers = readln().toIntOrNull() ?: 0

    val numbers = mutableListOf<Int>()

    for(i in 0 until amountOfNumbers) {
        println("Enter number #${i + 1}")
        val number = readln().toIntOrNull() ?: continue
        numbers.add(number)
    }

    for(number in numbers) {
        println(number)
    }

//    var i = 0
//    while(i < amountOfNumbers) {
//        println("Enter number #${i + 1}")
//        val number = readln().toIntOrNull() ?: continue // break stops the loop
//        numbers.add(number)
//        i++
//    }
//    println("Numbers: $numbers")

    println("Enter a string:")
    val input = readln()

    val finalString = buildString {
        for(i in input.lastIndex downTo 0) {
            append(input[i])
        }
    }
    println(finalString)
}