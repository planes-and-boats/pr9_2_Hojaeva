import PaySystem.*
//класс наследник класса Клиент
class Administrator (
    name: String,
    userId: Int,
    var password: String
    ): Client(userId){
    constructor(userId: Int, password: String): this(
        "не известно",
        userId,
        password
    )
    //переопределенная функция для входа
    override fun Entry() {
        super.Entry()
        print("Вы можете получить доступ администратора,\nно для это вы должны ввести пароль." +
                "\nВведите пароль администратора: ")
        var _password = readln()
        if (password == _password) {
            println("Пароль верный! Доступ администратора разрешен.")
        }
        else {
            println("Пароль неверный! Доступ закрыт.")
        }
    }
    //переопределенная функция вывода информации
    override fun DisplayInfo() {
        super.DisplayInfo()
        println("Роль: Администратор")
        println("Пароль для доступа администратора: $password")
    }
    //функция вблокировки карты
    fun BlockBankCard(card: BankCard) {
        println("--- Блокировка карты ---")
        var limit: Double
        var amount: Double
        do {
            print("Введите лимит платежа: ")
            limit = readln().toDouble()
            print("Введите сумму платежей: ")
            amount = readln().toDouble()
        } while (limit < 0 && amount < 0)
        if (amount > limit) {
            card.isAсtive = false
            println("Администратор заблокировал карту: ${card.cardNumber}")
            println("Карта заблокирована за превышение!")
        }
        else {
            print("Карта: ${card.cardNumber} не заблокирована. Превышения не было.")
        }
    }
}