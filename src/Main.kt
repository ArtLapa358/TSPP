<<<<<<< HEAD
fun main(){
    val obj = Reader()
    println("Регестрация")
    obj.authorize()

    if (obj.checkAccessLevel("reader")) println("Да") else println("Нет")
}

abstract class User{

    protected abstract var userid: Int
    protected abstract var login: String
    protected abstract var password: String
    protected abstract var name: String
    protected abstract var email: String
    protected abstract var accessLevel: String

    open fun authorize() {
        print("Введите id: ")
        userid = readLine()?.toInt()!!
        print("Введите имя: ")
        name = readLine().toString()
        print("Введите логин: ")
        name = readLine().toString()
        print("Введите пароль: ")
        name = readLine().toString()
        print("Введите email: ")
        name = readLine().toString()
    }
    abstract fun checkAccessLevel(accessLevel: String) : Boolean
    fun logout(){}
}


open class Librarian(_employeeid: Int = 0, _login: String = "", _email: String = "", _name: String = "",
                     _password: String = "", _position: String = "", _department: String = ""): User(){
    override var userid: Int = _employeeid
    override var login: String = _login
    override var password: String = _password
    override var name: String = _name
    override var email: String = _email
    override var accessLevel: String = "librarian"

    protected val position: String = _position
    protected  val department: String = _department

    override fun checkAccessLevel(_accessLevel: String) : Boolean{
        if (accessLevel == _accessLevel) return true else return false
    }

    fun giveBook(book: Book, reader: Reader){}
    fun returnBook(book: Book, reader: Reader){}
    fun addBookToCatalog(book: Book){}
    fun deleteBookFromCatalog(bookid: Int){}
    fun updateBookFromCatalog(bookid: Int){}
    fun manageUsers(user: User, action: String){}
}

class Reader (_readerid: Int = 0, _registrationDate: String = "", _login: String = "",
              _password: String = "", _name: String = "", _email: String = ""): User(){
    override var userid: Int = _readerid
    override var login: String = _login
    override var password: String = _password
    override var name: String = _name
    override var email: String = _email
    override var accessLevel: String = "reader"

    private var registrationDate: String = _registrationDate
    private var borrowedBooksCount: Int = 0
    private var borrowedBooks: ArrayList<Book> = arrayListOf()

    override fun checkAccessLevel(_accessLevel: String) : Boolean{
        if (accessLevel == _accessLevel) return true else return false
    }
    fun requestBook(bookid: Int){}
    fun viewBook(){}
}


class Manager
class Controller
class GiveBook
class Catalog
class Book
=======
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
>>>>>>> feature/diff-classes
