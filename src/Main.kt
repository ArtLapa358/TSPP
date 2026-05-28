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