package newspaper

abstract class BaseNewspaper : Print {
    abstract var name: String
    abstract var number: Int
    abstract var date: String

    open fun ShowBase() {
        println("Газета: $name, №$number от $date")
    }
}