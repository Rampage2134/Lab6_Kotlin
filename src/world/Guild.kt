package world

fun main() {
    val quests = mutableListOf<Quest>()

    for (i in 1..3) {
        println("Добавим квест #$i")
        val quest = Quest("Охота на гоблинов", 2, 3400, "Легкий")
        quest.printInfo()
        quests.add(quest)
        println()
    }

    println("Все доступные квесты:")
    for (quest in quests) {
        quest.printInfo()
    }

    val quest = Quest("Побег из замка", 5, 700, "Сложный")
    println("Квест сложный? ${quest.isHard()}")
}