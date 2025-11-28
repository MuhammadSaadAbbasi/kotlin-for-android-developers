fun main() {

    //    =======================================================================
    //                                    SETS
    //    =======================================================================
    val fruits = setOf("Apple", "Banana", "Mango", "Apple") // Duplicate ignored

    println("Fruit Set: $fruits")

    for (fruit in fruits) {
        println(fruit)
    }

    //    =======================================================================
    //                               MUTABLE SETS
    //    =======================================================================
    val cities = mutableSetOf("Karachi", "Lahore")

    println("Initial Cities: $cities")

    cities.add("Islamabad")
    cities.add("Lahore") // Duplicate ignored

    println("Cities after adding: $cities")

    cities.remove("Karachi")

    println("Cities after removal: $cities")

    if ("Lahore" in cities) {
        println("Lahore is in the set!")
    }
}
