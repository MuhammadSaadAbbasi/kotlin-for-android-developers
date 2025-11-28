fun main() {
//    =======================================================================
//                                  MAPS
//    =======================================================================
    // Create a Map of countries and their capitals
    val capitals = mapOf(
        "Pakistan" to "Islamabad",
        "India" to "New Delhi",
        "China" to "Beijing"
    )

    // Print the whole map
    println(capitals)

    // Access a value using a key
    println("Capital of Pakistan is: ${capitals["Pakistan"]}")

    // Loop through map entries
    for ((country, capital) in capitals) {
        println("$country → $capital")
    }
//    =======================================================================
//                                MUTABLE MAPS
//    =======================================================================
    // Create a MutableMap of student and their age
    val students = mutableMapOf(
        "Saad" to 20,
        "Ali" to 22
    )

    // Print initial map
    println("Initial Students: $students")

    // Add a new student
    students["Hiba"] = 19

    // Update value
    students["Ali"] = 23

    // Remove a student
    students.remove("Saad")

    // Print final map
    println("Updated Students: $students")

    // Loop through map
    for ((name, age) in students) {
        println("$name → $age years old")
    }

}
