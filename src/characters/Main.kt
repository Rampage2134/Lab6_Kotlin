package characters

import world.Quest
import magic.Spell

fun main() {

    val naruto = Hero(
        "Наруто", "Мужской", "Шиноби",
        150, 200, 5, "Ветер"
    )
    naruto.showStats()

    val kakashi = Hero(
        "Какаши", "Мужской", "Шиноби",
        250, 300, 15, "Молния"
    )
    kakashi.showStats()

    val orochimaru = Enemy("Орочимару", 350, "Ветер")

    naruto.castSpellOn(orochimaru, "Ресенган", 30)
    naruto.duel(kakashi)

    val fireWall = Spell("Огненная стена",5,3,"\uD83D\uDD25")
    fireWall.cast()

    val iceSheet = Spell("Ледяной щит", 4, "\u2744\uFE0F")
    iceSheet.cast()

    val spell = Spell()

    println(fireWall.area())
    println(iceSheet.area())
    println(spell.area())

    val hero1 = Hero(name = "Артур", hp = 100)
    println("Герой жив? ${hero1.isAlive()}")
    val hero2 = Hero(name = "Артур", hp = 0)
    println("Герой жив? ${hero2.isAlive()}")

    val easyQuest = Quest("Сбор трав", 2, 100, "Лёгкий")
    val hardQuest = Quest("Охота на дракона", 10, 1000, "Сложный")

    hero1.canAcceptQuest(easyQuest)
    hero1.canAcceptQuest(hardQuest)

    val enemy1 = Enemy("Гоблин", 30)
    println(enemy1.getThreatLevel())

    val enemy2 = Enemy("Орк", 100)
    println(enemy2.getThreatLevel())

    val enemy3 = Enemy("Дракон", 200)
    println(enemy3.getThreatLevel())

    val zombie = Enemy("Зомби", -100)
    println(zombie.getThreatLevel())
}