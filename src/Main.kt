import newspaper.Newspaper
import kotlinx.coroutines.*

fun main() = runBlocking {
    try{
        println("----- ГАЗЕТЫ -----")
        val newspapers = Array(3) { Newspaper() }
        for (i in 0 until newspapers.size){
            println("Газета ${i + 1}")
            print("Введите название: ")
            newspapers[i].name = readLine()!!.toString()
            print("Введите номер газеты: ")
            newspapers[i].number = readLine()!!.toInt()
            print("Введите дату выпуска (ДД-ММ-ГГГГ): ")
            newspapers[i].date = readLine()!!.toString()
        }

        println("----- ВЫВОД ИНФОРМАЦИИ -----")
        for (i in newspapers.indices){
            println("\nГазета ${i + 1}:")
            newspapers[i].printInfo()
        }

        println("\n----- ВЫВОД ЧЕРЕЗ ShowBase() -----")
        for (i in newspapers.indices) {
            newspapers[i].ShowBase()
        }

        println("\n----- ФУНКЦИЯ С ЗАДЕРЖКОЙ (2 сек) -----")
        newspapers[0].printWithDelay()

        print("\nВведите количество запусков для сопрограммы: ")
        val count = readLine()!!.toInt()

        println("\n----- ЗАПУСК СОПРОГРАММЫ -----")
        newspapers[0].processInCoroutine("Обработка", count)
    }
    catch (e: NumberFormatException){println("Ошибка: некорректный формат данных")}
    catch (e: Exception) { println("Ошибка: ${e.message}")}
}