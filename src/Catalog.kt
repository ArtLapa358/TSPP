class Catalog {
    private var catalogId: Int = 1
    val name: String = "Основной каталог"
    private val books: MutableList<Book> = mutableListOf()
    private val borrowingRecords: MutableList<BorrowingRecord> = mutableListOf()
    private var recordCounter = 1

    fun addBook(book: Book) {
        books.add(book)
        println("Книга '${book.title}' успешно добавлена в каталог.")
    }

    fun removeBook(bookId: Int) {
        val book = books.find { it.bookId == bookId }
        if (book != null) {
            books.remove(book)
            println("Книга '${book.title}' удалена из каталога.")
        } else {
            println("Книга с ID $bookId не найдена.")
        }
    }

    fun getBookById(bookId: Int): Book? = books.find { it.bookId == bookId }

    fun displayCatalog(searchQuery: String = "") {
        println("\n--- Каталог книг ---")
        val filtered = books.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.author.contains(searchQuery, ignoreCase = true)
        }
        if (filtered.isEmpty()) println("Книги не найдены.")
        else filtered.forEach { println(it.getBookInfo()) }
        println("--------------------\n")
    }

    fun createBorrowingRecord(bookId: Int, readerId: Int): Boolean {
        val book = getBookById(bookId) ?: return false

        if (!book.checkAvailability()) {
            println("Ошибка: Нет доступных экземпляров книги '${book.title}'.")
            return false
        }

        book.availableCopies--
        val record = BorrowingRecord(
            recordId = recordCounter++,
            bookId = bookId,
            readerId = readerId,
            borrowDate = java.time.LocalDate.now().toString()
        )
        borrowingRecords.add(record)
        println("Запись о выдаче книги '${book.title}' создана.")
        return true
    }

    fun closeBorrowingRecord(bookId: Int, readerId: Int): Boolean {
        val record = borrowingRecords.find { it.bookId == bookId && it.readerId == readerId && it.isActive }
        if (record != null) {
            record.isActive = false
            record.returnDate = java.time.LocalDate.now().toString()

            val book = getBookById(bookId)
            if (book != null) {
                book.availableCopies++
                println("Книга '${book.title}' успешно возвращена и запись закрыта.")
                return true
            }
        }
        println("Ошибка: Активная запись о выдаче этой книги этому читателю не найдена.")
        return false
    }
}