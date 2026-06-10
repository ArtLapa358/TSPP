class Reader(
    userId: Int, login: String, password: String, name: String, email: String,
    val readerId: Int,
    val registrationDate: String
) : User(userId, login, password, name, email, "reader") {

    var borrowedBooksCount: Int = 0
    private val borrowedBooks: MutableList<Book> = mutableListOf()

    fun addBorrowedBook(book: Book) {
        borrowedBooks.add(book)
        borrowedBooksCount++
    }

    fun removeBorrowedBook(book: Book) {
        borrowedBooks.remove(book)
        borrowedBooksCount--
    }

    fun viewBorrowedBooks() {
        println("\n--- Ваши книги ---")
        if (borrowedBooks.isEmpty()) println("У вас нет взятых книг.")
        else borrowedBooks.forEach { println(it.getBookInfo()) }
        println("------------------\n")
    }

    override fun viewMenu() {
        println("\n=== МЕНЮ ЧИТАТЕЛЯ ===")
        println("1. Просмотр каталога книг и запрос книги")
        println("2. Мои взятые книги")
        println("3. Выход из системы")
        print("Выберите действие: ")
    }
}