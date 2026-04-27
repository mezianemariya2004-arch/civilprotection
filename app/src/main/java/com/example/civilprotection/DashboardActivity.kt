package com.example.civilprotection

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnCo: LinearLayout
    private lateinit var btnFeedback: LinearLayout

    private lateinit var btnAbout: LinearLayout
    private lateinit var btnUnits: LinearLayout
    private lateinit var profileIcon: ImageView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        btnCo = findViewById(R.id.btnCo)
        btnFeedback = findViewById(R.id.btnFeedback)
        btnAbout = findViewById(R.id.btnAbout)
        btnUnits = findViewById(R.id.btnUnits)

        profileIcon = findViewById(R.id.ivProfileImage)

        val userNameText = findViewById<TextView>(R.id.userNameText)

        val dateView = findViewById<TextView?>(R.id.dateText)

        val user = UserManager.currentUser
        userNameText.text = user?.name ?: "User"

        dateView?.let {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            it.text = sdf.format(Date())
        }

        findViewById<TextView>(R.id.menuNewReport).setOnClickListener {
            startActivity(Intent(this, NewReportActivity::class.java))
        }

        findViewById<TextView>(R.id.menuMyReports).setOnClickListener {
            startActivity(Intent(this, MyReportsActivity::class.java))
        }

        findViewById<TextView>(R.id.menuAlerts).setOnClickListener {
            startActivity(Intent(this, AlertsActivity::class.java))
        }

        btnCo.setOnClickListener {
            startActivity(Intent(this, ContactUsActivity::class.java))
        }

        btnFeedback.setOnClickListener {
            startActivity(Intent(this, FeedbackActivity::class.java))
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        btnUnits.setOnClickListener {
            startActivity(Intent(this, UnitsActivity::class.java))
        }

        profileIcon.setOnClickListener {
            val popup = PopupMenu(this, profileIcon)

            popup.menu.add("My Profile")
            popup.menu.add("Logout")

            popup.setOnMenuItemClickListener {
                when (it.title) {
                    "My Profile" -> startActivity(Intent(this, MyProfileActivity::class.java))
                    "Logout" -> {
                        UserManager.logout()
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    }
                }
                true
            }

            popup.show()
        }
    }
}