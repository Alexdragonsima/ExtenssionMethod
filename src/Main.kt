//1
fun String.printLength() {
    println("Длина строки: ${this.length}")
}

//2
class Box {
    var width: Int = 0
    var height: Int = 0
}

fun Box.area(): Int {
    return width * height
}

//3
class User {
    var name: String = ""
    var age: Int = 0
}

fun User.isAdult(): Boolean {
    return age >= 18
}

fun main() {
    //1
    println("=== 1 ===")
    val text: String? = "Hello"
    text?.let {
        it.printLength()
    }
    //2
    println("\n=== 2 ===")
    val box = Box().apply {
        width = 10
        height = 5
    }.also { println("Object created") }
    val area = box.area()
    println("Area: $area")
    //3
    println("\n=== 3 ===")
    val user = User().apply {
        name = "Anna"
        age = 20
    }
    user.run {
        if (isAdult()) {
            println("Adult")
        } else {
            println("not Adult")
        }
    }
    with(user) {
        println("Name: $name, age:$age")
    }
}