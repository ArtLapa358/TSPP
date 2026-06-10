open class Librarian(
    userId: Int, login: String, password: String, name: String, email: String,
    val employeeId: Int,
    val position: String,
    val department: String
) : User(userId, login, password, name, email, "librarian") {

    override fun viewMenu() {
        println("\n=== МЕНЮ БИБЛИОТЕКАРЯ ===")
        println("1. Просмотр всего каталога")
        println("2. Добавить книгу в каталог")
        println("3. Удалить книгу из каталога")
        println("4. Выдать книгу читателю")
        println("5. Принять возврат книги от читателя")
        println("6. Выход из системы")
        print("Выберите действие: ")
    }
}