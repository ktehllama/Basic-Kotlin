fun main() {
    val input = readln().toIntOrNull()
    val favoriteNumbers = intArrayOf(4, 5, 6)
    // favoriteNumbers[1] = 9 changes the 5 to a 9

    println("Length of favoriteNumbers is ${favoriteNumbers.size}") // size is len
    if (input != null && input in 0..favoriteNumbers.lastIndex) { // last index gives basically the size - 1 to get the last "true" index if it started from 0
        println("Your number is ${favoriteNumbers[input]}")
    } else {
        println("Index does not exist")
    }
}