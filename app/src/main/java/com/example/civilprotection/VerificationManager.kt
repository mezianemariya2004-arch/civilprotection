package com.example.civilprotection

object VerificationManager {

    private val codes = mutableMapOf<String, String>()

    fun generateCode(email: String): String {
        val code = (1000..9999).random().toString()
        codes[email] = code
        return code
    }

    fun verifyCode(email: String, enteredCode: String): Boolean {
        val realCode = codes[email]
        return realCode != null && realCode == enteredCode
    }
}