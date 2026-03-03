import PaySystem.*
class Order (
    var nameOrder: String,
    var orderId: Int,
    var cost: Double
    ){
    constructor(order_id: Int): this(
        "не известно",
        order_id,
        0.0
    )
    //функция вывода информации
    fun DisplayInfo() {
        println("--- Информация о заказе ---")
        println("Заказ: $nameOrder" +
                "\nID: $orderId" +
                "\nСтоимость: $cost")
    }
    //функция оплаты заказа
    fun PayOrder(card: BankCard) {
        println("--- Оплата заказа ---")
        if (card.isAсtive) {
            if (card.amountMoney >= cost) {
                card.amountMoney -= cost
                println("Вы оплатили заказ!" +
                        "\nЗаказ '$nameOrder' успешно оплачен картой №${card.cardNumber}.")
            } else {
                var diff = cost - card.amountMoney
                println("Недостаточно средств на карте. Не хватает: $diff")
            }
        }
        else {
            println("Оплата заказа $nameOrder невозможна: карта заблокирована.")
        }
    }
    //функция смены названия
    fun UpdateCost() {
        println("--- Смена стоимости ---")
        var newCost: Double
        do {
            print("Введите новую стоимость заказа: ")
            newCost = readln().toDouble()
        } while (newCost < 0)
        println("Цена изменена: $cost -> $newCost")
        cost = newCost
    }
}