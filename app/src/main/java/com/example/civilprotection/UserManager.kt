package com.example.civilprotection

object UserManager {

    data class User(
        val name: String,
        val city: String,
        val email: String,
        val password: String,
        val phone: String
    )

    private val users = mutableListOf<User>(
        User("Admin", "HQ", "admin@civilprotection.com", "admin123", "0000000000")
    )

    var currentUser: User? = null

    fun register(user: User): Boolean {
        if (users.any { it.email == user.email }) return false
        users.add(user)
        return true
    }

    fun login(email: String, password: String): String {

        val user = users.find { it.email == email }
            ?: return "USERNAME_NOT_FOUND"

        if (user.password != password)
            return "WRONG_PASSWORD"

        currentUser = user
        return "SUCCESS"
    }

    fun logout() {
        currentUser = null
    }
}