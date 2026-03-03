import PaySystem.*
class BankCard (
    var cardNumber: Int,
    var password: String,
    var amountMoney: Double,
    var isAсtive: Boolean = true
    ){
        constructor(cardNumber: Int, password: String): this(
            cardNumber,
            password,
            0.0,
            true
        )
    //функция вывода информации
    fun DisplayInfo() {
        println("--- Информация о карте---")
        println("Номер карты: $cardNumber\nПароль: $password\nБаланс: $amountMoney" +
                "\nСтатус: ${if (isAсtive) "Активна" else "Заблокирована"}")
    }
    //функция блокировки карты
    fun BlockBankCard() {
        println("--- Блокировка карты ---")
        isAсtive = false
        println("Карта c номером: $cardNumber успешно заблокированна.")
    }
    //функция оплаты
    fun Pay() {
        println("--- Оплата ---")
        if (isAсtive) {
            var money: Double
            do {
                print("Введите сумму оплаты: ")
                money = readln().toDouble()
            } while (money < 0)
            if (money <= amountMoney) {
                amountMoney -= money
                println("Оплата прошла успешно. Текущий баланс: $amountMoney")
            } else {
                var diff = money - amountMoney
                println(
                    "Ошибка!" +
                            "\nНа счету не хватает средств. Не достает: $diff"
                )
            }
        }
        else {
            println("Ошибка! Карта заблокированна.")
        }
    }
}