fun main() {
    var fruits = mutableListOf<String>()
    for(i in 1..3){
        print("Add Fruit: ")
        fruits.add(readln())
    }
    println(fruits)
}
