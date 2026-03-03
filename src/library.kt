package library
//базовый класс
open class Publication(
    var title: String,
    var genre: String,
    var author: String,
    var price: Double
){
    constructor(title: String, price: Double): this(
        title,
        "неизвестно",
        "неизвестно",
        price
    )
    //функция вывода информации
    open fun info() {
        println("--- Информационная арточка ---")
        println("Издание: '$title'" +
                "\nЖанр: $genre" +
                "\nАвтор: $author" +
                "\nЦена: $price руб.")
    }
    //функция смены цены
    fun updatePrice() {
        println("--- Смена цены ---")
        var newPrice: Double
        do {
            print("Введите новую цену (> 0): ")
            newPrice = readln().toDouble()
        } while (newPrice < 0)
        println("Смена цены: $price -> $newPrice")
        price = newPrice
    }
    //функция смены жанра
    fun updateGenre() {
        println("--- Смена жанра ---")
        print("Введите новый жанр: ")
        var newGenre = readln()
        println("Смена жанра: $genre -> $newGenre")
    }
}
//класс наследник класса Издание
class GraphicNovel(
    title: String,
    genre: String,
    author: String,
    price: Double
): Publication(title, price){
    constructor(title: String, price: Double): this(
        title,
        "неизвестно",
        "неизвестно",
        price
    )
    //переопределенная функция вывода информации
    override fun info() {
        print("[КОМИКС]")
        super.info()
    }
}