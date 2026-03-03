package PaySystem
//базовый класс
open class Client (
    var name: String,
    var userId: Int,
    ){
    constructor(userId: Int): this("не известно", userId)
    //функция для входа
    open fun Entry() {
        println("--- Вход в систему ---")
        print("Введите свое ID: ")
        var id = readln().toInt()
        if (id == userId) {
            println("Вы успешно вошли в систему!")
        }
        else {
            println("Неверные данные! Вход закрыт!")
        }
    }
    //функция вывода информации
    open fun DisplayInfo() {
        println("--- Информация о клиенте ---")
        println("Имя: $name\nID: $userId")
    }
    //функция смена имени
    fun UpdateName() {
        println("--- Смена имени ---")
        print("Введите новое имя: ")
        var newName = readln()
        println("Смена имени: $name -> $newName")
        name = newName
    }
}