package com.example.civilprotection

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etFamilyName: EditText
    private lateinit var etCity: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etPhone: EditText
    private lateinit var tvError: TextView
    private lateinit var btnRegister: Button
    private lateinit var profileImage: ImageView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        etName = findViewById(R.id.etName)
        etFamilyName = findViewById(R.id.etFamilyName)
        etCity = findViewById(R.id.etCity)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etPhone = findViewById(R.id.etPhone)
        tvError = findViewById(R.id.tvError)
        btnRegister = findViewById(R.id.btnRegister)
        profileImage = findViewById(R.id.profileImage)

        val tvLogin = findViewById<TextView>(R.id.tvLogin)

        tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }



        profileImage.setOnClickListener {
            Toast.makeText(this, "Camera will be added later", Toast.LENGTH_SHORT).show()
        }

        btnRegister.setOnClickListener {

            val name = etName.text.toString().trim()
            val familyName = etFamilyName.text.toString().trim()
            val city = etCity.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            if (name.isEmpty() || familyName.isEmpty() || city.isEmpty()
                || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {

                tvError.text = "Please fill all fields"
                return@setOnClickListener
            }

            val success = UserManager.register(
                UserManager.User(
                    name = "$name $familyName",
                    city = city,
                    email = email,
                    password = password,
                    phone = phone
                )
            )

            if (!success) {
                tvError.text = "Email already used"
            } else {

                val code = VerificationManager.generateCode(email)

                val intent = Intent(this, ConfirmationActivity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("code", code)
                startActivity(intent)

            }
        }
    }
}