import java.awt.Choice
import kotlin.random.Random

fun main() {

    println("Камень-Ножницы-Бумага")
    println("Выберите:")
    println("1 - Камень, 2 - Ножницы, 3 - Бумага")

    var result =""
    while (result.isEmpty()) {
        println("Ваш выбор:")
        val playChoice = readln().toIntOrNull()

        if (playChoice !in 1..3) {
            println("Неверный ввод")
            println("Введите число от 1 до 3")
        }
        val comChoice = Random.nextInt(1, 4)
        println("Компьютер выбрал:${getChoiceName(comChoice)}")
        println("Вы выбрали:${getChoiceName(playChoice)}")

        result = mineWinner(playChoice , comChoice)
    }
    println(result)
    }
private fun getChoiceName(choice: Int): String {
    return when (choice){
    1->"Камень"
    2->"Ножницы"
    3->"Бумага"
    else ->"Ошибка"
    }
}
private fun mineWinner(player: Int, comp: Int): String{
    return when {
        player == comp ->{
            "Ничья. Игра переигрывается"
        }
        (player == 1 && comp == 2) || (player == 2 && comp == 3) || (player == 3 && comp == 1 ) ->
            "Вы победили"
        else -> "Компьютер победил"
    }
}