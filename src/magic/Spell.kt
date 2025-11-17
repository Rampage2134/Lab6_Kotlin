package magic

class Spell (
    val name: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val symbol: String = ""
) {

    constructor(name: String, size: Int, symbol: String) :
            this(name, size, size, symbol)

    constructor() : this("", 0, 0)


    fun cast() {
        println("Кастуем ${name}")
        repeat(height) {
            repeat(width) {
                print(symbol)
            }
            println()
        }
    }

    fun area(): Int {
        return width * height
    }

    fun description(): String {
        return "Заклинание ${name} занимает область ${height}x${width} и использует символ ${symbol}"
    }
}