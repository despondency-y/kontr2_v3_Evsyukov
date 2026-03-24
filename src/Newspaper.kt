package newspaper

import kotlinx.coroutines.*

class Newspaper : BaseNewspaper {
    override var name: String = ""
    override var number: Int = 0
    override var date: String = ""

    constructor() : super()

    constructor(name: String, number: Int, date: String) : this() {
        this.name = name
        this.number = number
        this.date = date
    }

    override fun printInfo() {
        println("----- ИНФОРМАЦИЯ -----")
        println("Название: $name")
        println("Номер: $number")
        println("Дата выпуска: $date")
    }

    override fun processData(data: String) {
        println("Обработка данных: $data")
    }

    fun printWithDelay() {
        Thread.sleep(2000)
        println("\n----- Вывод с задержкой 2 сек -----")
        printInfo()
    }

    suspend fun processInCoroutine(data: String, count: Int) {
        for (i in 1..count) {
            delay(1000L)
            println("\nЗапуск $i из $count")
            processData("$data - запуск $i")
        }
    }
}