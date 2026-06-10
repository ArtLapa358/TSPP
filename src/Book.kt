class Book(
    val bookId: Int,
    var title: String,
    var author: String,
    var isbn: String,
    var publishYear: Int,
    var publisher: String,
    var category: String,
    var totalCopies: Int,
    var availableCopies: Int,
    var location: String,
    val requiredAccessLevel: String = "reader" // "reader" или "restricted"
) {
    fun getBookInfo(): String {
        return "[$bookId] '$title' ($author) | Доступно: $availableCopies/$totalCopies | Уровень: $requiredAccessLevel"
    }

    fun checkAvailability(): Boolean = availableCopies > 0

    fun isAvailableForLevel(userAccessLevel: String): Boolean {
        if (userAccessLevel == "librarian" || userAccessLevel == "manager" || userAccessLevel == "head") return true
        return requiredAccessLevel == "reader"
    }
}