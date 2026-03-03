import PaySystem.*
class BankAccount (
    var accountNumber: Int,
    var password: String,
    var amountMoney: Double,
    var isActive: Boolean = true
    ){
    constructor( accountNumber: Int, password: String): this(
    accountNumber,
    password,
    0.0,
        true
    )
    //функция вывода информации
    fun DisplayInfo() {
        println("--- Информация о счете ---")
        println("Номер счета: $accountNumber" +
                "\nСтатус счета: ${if (isActive) "Активен" else "Аннулирован"}" +
                "\nБаланс: $amountMoney" +
                "\nПароль для доступа к счету: $password")
    }
    //функция перевода платежа
    fun Payment(targetAccount: BankAccount) {
        println("--- Перевод ---")
        if (isActive) {
            var money: Double
            do {
                print("Введите сумму для перевода на счет №${targetAccount.accountNumber} ( > 0): ")
                money = readln().toDouble()
            } while (money < 1)
            if (money <= amountMoney) {
                amountMoney -= money
                targetAccount.amountMoney += money
                println("Перевод выполнен. Ваш остаток: $amountMoney")
            } else {
                var diff = money - amountMoney
                println(
                    "Ошибка!" +
                            "\nНа счету не хватает средств. Не достает: $diff"
                )
            }
        }
        else {
            println("Ошибка: Счет аннулирован.")
        }
    }
    //функция аннулирования счета
    fun Cancel() {
        println("--- Аннулирование счета ---")
        isActive = false
        amountMoney = 0.0
        println("Счет №$accountNumber аннулирован.")
    }
}