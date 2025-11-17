package world

class Quest (
    var title: String = "",
    var duration: Int = 0,
    var reward: Int = 0,
    var difficult: String = ""
) {


    fun printInfo() {
        println("Название квеста: ${this.title}\n" +
                "Время выполнения: ${this.duration}\n" +
                "Награда: ${this.reward} золотых\n" +
                "Уровень сложности: ${this.difficult}")
    }

    fun isHard(): Boolean {
        return difficult.lowercase() == "Сложный"
    }

    fun goldPerHour(): Int {
        require(duration >= 0 && reward >= 0) {
            "Длительность и награда не могут быть отрицательными!"
        }
        if (duration == 0) return 0
        return reward / duration
    }

//    constructor(title: String, duration: Int, reward: Int, difficult: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficult = difficult
//    }
}