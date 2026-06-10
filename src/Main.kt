import kotlin.system.exitProcess


class LibrarySystem {
    val catalog = Catalog()
    // Список пользователей теперь приватный, доступ к нему осуществляется через методы
    private val users: MutableList<User> = mutableListOf()

    init {
        // Предварительная загрузка тестовых данных
        catalog.addBook(Book(1, "Грокаем алгоритмы", "Адитья Бхаргава", "978-5-97060-842-4", 2022, "Питер", "IT", 3, 3, "Зал А"))
        catalog.addBook(Book(2, "Секретные архивы", "Агент Смит", "000-0-0000-000-0", 2020, "СпецИздат", "Секретно", 2, 2, "Спецхран", "restricted"))

        users.add(Reader(1, "reader", "123", "Иван Иванов", "ivan@test.com", 101, "2023-01-15"))
        users.add(Librarian(2, "lib", "123", "Петр Петров", "petr@test.com", 501, "Старший библиотекарь", "Художественная литература"))
    }

    fun login(login: String, password: String): User? {
        return users.find { it.login == login && it.password == password }
    }

    // Публичный метод для поиска читателя по ID (исправляет ошибку компиляции)
    fun getReaderById(readerId: Int): Reader? {
        return users.find { it is Reader && (it as Reader).readerId == readerId } as? Reader
    }
}


fun main() {
    val system = LibrarySystem()
    var currentUser: User? = null

    println("Добро пожаловать в систему 'Корпоративная библиотека'")
    println("Тестовые аккаунты:")
    println("Читатель: логин 'reader', пароль '123' (ID читателя: 101)")
    println("Библиотекарь: логин 'lib', пароль '123'")

    while (true) {
        if (currentUser == null) {
            println("\n--- АВТОРИЗАЦИЯ ---")
            print("Логин: ")
            val login = readlnOrNull()?.trim() ?: ""

            if (login == "exit") exitProcess(0)

            print("Пароль: ")
            val password = readlnOrNull()?.trim() ?: ""

            currentUser = system.login(login, password)
            if (currentUser == null) {
                println("Неверный логин или пароль! Попробуйте еще раз.")
            } else {
                println("Добро пожаловать, ${currentUser.name}! Уровень доступа: ${currentUser.accessLevel}")
            }
        } else {
            currentUser!!.viewMenu()
            val choice = readlnOrNull()?.toIntOrNull()

            when (choice) {
                1 -> {
                    if (currentUser is Reader) {
                        system.catalog.displayCatalog()
                        print("Введите ID книги для запроса (или 0 для отмены): ")
                        val bookId = readlnOrNull()?.toIntOrNull() ?: 0
                        if (bookId != 0) {
                            val book = system.catalog.getBookById(bookId)
                            if (book != null && book.checkAvailability() && book.isAvailableForLevel(currentUser.accessLevel)) {
                                if (system.catalog.createBorrowingRecord(bookId, currentUser.readerId)) {
                                    currentUser.addBorrowedBook(book)
                                }
                            } else {
                                println("Ошибка: Книга недоступна или у вас нет прав доступа.")
                            }
                        }
                    } else if (currentUser is Librarian) {
                        system.catalog.displayCatalog()
                    }
                }
                2 -> {
                    if (currentUser is Reader) {
                        currentUser.viewBorrowedBooks()
                    } else if (currentUser is Librarian) {
                        print("Введите название книги: ")
                        val title = readlnOrNull() ?: ""
                        print("Введите автора: ")
                        val author = readlnOrNull() ?: ""
                        print("Введите ISBN: ")
                        val isbn = readlnOrNull() ?: ""
                        print("Введите год издания: ")
                        val year = readlnOrNull()?.toIntOrNull() ?: 2024
                        print("Введите издательство: ")
                        val publisher = readlnOrNull() ?: ""
                        print("Введите категорию: ")
                        val category = readlnOrNull() ?: ""
                        print("Введите общее кол-во экземпляров: ")
                        val total = readlnOrNull()?.toIntOrNull() ?: 1

                        val newBook = Book(
                            bookId = (100..999).random(),
                            title = title, author = author, isbn = isbn, publishYear = year,
                            publisher = publisher, category = category, totalCopies = total,
                            availableCopies = total, location = "Новые поступления"
                        )
                        system.catalog.addBook(newBook)
                    }
                }
                3 -> {
                    if (currentUser is Librarian) {
                        print("Введите ID книги для удаления: ")
                        val bookId = readlnOrNull()?.toIntOrNull() ?: 0
                        system.catalog.removeBook(bookId)
                    } else {
                        currentUser.logout()
                        currentUser = null
                    }
                }
                4 -> {
                    if (currentUser is Librarian) {
                        print("Введите ID читателя: ")
                        val readerId = readlnOrNull()?.toIntOrNull() ?: 0
                        print("Введите ID книги: ")
                        val bookId = readlnOrNull()?.toIntOrNull() ?: 0

                        // ИСПРАВЛЕНИЕ: используем публичный метод getReaderById вместо прямого доступа к system.users
                        val reader = system.getReaderById(readerId)

                        if (reader != null) {
                            val book = system.catalog.getBookById(bookId)
                            if (book != null) {
                                if (system.catalog.createBorrowingRecord(bookId, reader.readerId)) {
                                    reader.addBorrowedBook(book)
                                }
                            } else {
                                println("Книга с таким ID не найдена.")
                            }
                        } else {
                            println("Читатель с ID $readerId не найден в системе.")
                        }
                    }
                }
                5 -> {
                    if (currentUser is Librarian) {
                        print("Введите ID читателя: ")
                        val readerId = readlnOrNull()?.toIntOrNull() ?: 0
                        print("Введите ID возвращаемой книги: ")
                        val bookId = readlnOrNull()?.toIntOrNull() ?: 0

                        if (system.catalog.closeBorrowingRecord(bookId, readerId)) {
                            val reader = system.getReaderById(readerId)
                            val book = system.catalog.getBookById(bookId)
                            if (reader != null && book != null) {
                                reader.removeBorrowedBook(book)
                            }
                        }
                    }
                }
                6 -> {
                    if (currentUser is Librarian) {
                        currentUser.logout()
                        currentUser = null
                    } else {
                        println("Неверный выбор для текущего пользователя.")
                    }
                }
                0, null -> {
                    println("Завершение работы программы.")
                    exitProcess(0)
                }
                else -> println("Неверная команда. Попробуйте еще раз.")
            }
        }
    }
}