import PaySystem.*
import library.Publication as Book
import library.GraphicNovel as Comic
fun main() {
    try {
        //массив с объектами классов пакета системы платежей
        var paySystem = Array(5) { i ->
            when(i) {
                0 -> Client(0)
                1 -> BankCard(0, "")
                2 -> BankAccount(0, "")
                3 -> Order(0)
                else -> Administrator(0, "")
            }
        }
        println("=== Регистрация объектов в системе ===")       //заполнение массива, создание объектов
        for (item in paySystem) {
            when(item) {
                is Administrator -> {
                    println("Создаем Администратора:")
                    print("Введите имя администратора: ")
                    item.name = readln()
                    print("Введите ID администратора: ")
                    item.userId = readln().toInt()
                    print("Введите пароль администратора: ")
                    item.password = readln()
                }
                is Client -> {
                    println("Создаем Клиента:")
                    print("Введите имя клиента: ")
                    item.name = readln()
                    print("Введите ID клиента: ")
                    item.userId = readln().toInt()
                }
                is BankCard -> {
                    println("Создаем Карту:")
                    print("Введите номер карты: ")
                    item.cardNumber = readln().toInt()
                    print("Введите пароль: ")
                    item.password = readln()
                    print("Введите сумму денег: ")
                    item.amountMoney = readln().toDouble()
                }
                is BankAccount -> {
                    println("Создаем Счет:")
                    print("Введите номер счета: ")
                    item.accountNumber = readln().toInt()
                    print("Введите пароль: ")
                    item.password = readln()
                    print("Введите баланс счета: ")
                    item.amountMoney = readln().toDouble()
                }
                is Order -> {
                    println("Создаем Заказ:")
                    print("Введите название заказа: ")
                    item.nameOrder = readln()
                    print("Введите ID заказа: ")
                    item.orderId = readln().toInt()
                    print("Введите стоимость заказа: ")
                    item.cost = readln().toDouble()
                }
            }
        }
        println("=== Действие над объектами ===")       //вызов функций
        for (item in paySystem) {
            when (item) {
                is Administrator -> {
                    item.Entry()
                    item.DisplayInfo()
                    item.BlockBankCard(paySystem[1] as BankCard)
                }
                is Client -> {
                    item.Entry()
                    item.DisplayInfo()
                    item.UpdateName()
                }
                is BankCard -> {
                    item.DisplayInfo()
                    item.Pay()
                    item.BlockBankCard()
                }
                is BankAccount -> {
                    item.DisplayInfo()
                    item.Payment(item)
                    item.Cancel()
                }
                is Order -> {
                    item.DisplayInfo()
                    item.UpdateCost()
                    item.PayOrder(paySystem[1] as BankCard)
                }
            }
        }
        //массив с объектами классов пакета библиотеки
        var editions = Array(4) { i ->
            if (i in 0..1) Book("", 0.0)
            else if (i in 2..3) Comic("", 0.0)
        }
        println("=== Регистрация изданий в библиотеке ===")     //заполнение данных
        for (item in editions) {
            when(item) {
                is Comic -> {
                    print("Введите название: ")
                    item.title = readln()
                    print("Введите жанр: ")
                    item.genre = readln()
                    print("Введите автора: ")
                    item.author = readln()
                    print("Введите цену: ")
                    item.price = readln().toDouble()
                }
                is Book -> {
                    print("Введите название: ")
                    item.title = readln()
                    print("Введите жанр: ")
                    item.genre = readln()
                    print("Введите автора: ")
                    item.author = readln()
                    print("Введите цену: ")
                    item.price = readln().toDouble()
                }
            }
        }
        println("=== Действие над объектами ===")       //вызов функций
        for (item in editions) {
            when(item) {
                is Comic -> {
                    item.info()
                    item.updateGenre()
                    item.updatePrice()
                }
                is Book -> {
                    item.info()
                    item.updateGenre()
                    item.updatePrice()
                }
            }
        }
    }
    catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}