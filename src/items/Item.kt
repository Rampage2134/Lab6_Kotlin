package items

class Item (
    var name: String = "",
    var price: Int = 0
) {
//    constructor(name: String, price: Int) {
//        this.name = name
//        this.price = price
//    }

    fun displayInfo() {
        println("Товар: ${name}, цена: ${price}")
    }


}