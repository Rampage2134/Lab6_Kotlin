package world

class Contract (
    var clientName : String = "",
    var taskDescription: String = "",
    var reward: Int = 0,
    var isUrgent: Boolean = false
) {

    fun printContractInfo() {
        println("Заказчик: ${clientName}")
        println("Задача: ${taskDescription}")
        println("Награда: ${reward} монет")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
    }


}