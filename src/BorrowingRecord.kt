data class BorrowingRecord(
    val recordId: Int,
    val bookId: Int,
    val readerId: Int,
    val borrowDate: String,
    var returnDate: String? = null,
    var isActive: Boolean = true
)