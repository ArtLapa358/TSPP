abstract class User(
    val userId: Int,
    var login: String,
    var password: String,
    var name: String,
    var email: String,
    val accessLevel: String
) {
    abstract fun viewMenu()

    fun logout() {
        println("Вы успешно вышли из системы.")
    }

    fun checkAccessLevel(requiredLevel: String): Boolean {
        val levels = mapOf("reader" to 1, "librarian" to 2, "head" to 3, "manager" to 4)
        val userLevel = levels[this.accessLevel] ?: 0
        val reqLevel = levels[requiredLevel] ?: 0
        return userLevel >= reqLevel
    }
}