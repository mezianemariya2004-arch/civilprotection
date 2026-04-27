package com.example.civilprotection

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    private lateinit var etCode: EditText
    private lateinit var btnConfirm: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        etCode = findViewById(R.id.codeInput)
        btnConfirm = findViewById(R.id.confirmbtn)

        val correctCode = intent.getStringExtra("code")
        val email = intent.getStringExtra("email")

        val tvInfo = findViewById<TextView>(R.id.tvInfo)
        val tvResend = findViewById<TextView>(R.id.resendCode)
        val tvPhone = findViewById<TextView>(R.id.switchToPhone)

        tvInfo.text = "You will receive a code at $email"

        tvResend?.setOnClickListener {
            Toast.makeText(this, "New code sent", Toast.LENGTH_SHORT).show()
        }

        tvPhone?.setOnClickListener {
            Toast.makeText(this, "Code sent to phone", Toast.LENGTH_SHORT).show()
        }

        btnConfirm.setOnClickListener {

            val enteredCode = etCode.text.toString()

            if (VerificationManager.verifyCode(email ?: "", enteredCode)){
                Toast.makeText(this, "Account confirmed!", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, DashboardActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Wrong code", Toast.LENGTH_SHORT).show()
            }
        }
    }
}