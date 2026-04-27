package com.example.civilprotection

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AdminCloseReportActivity : AppCompatActivity() {

    private val ADMIN_EMAIL = "admin@civilprotection.com"
    private val ADMIN_PASSWORD = "admin123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_close_report)

        val reportId = findViewById<EditText>(R.id.etReportId)
        val status = findViewById<EditText>(R.id.etStatus)
        val notes = findViewById<EditText>(R.id.etNotes)
        val button = findViewById<Button>(R.id.btnCloseReport)

        val email = intent.getStringExtra("email")
        val password = intent.getStringExtra("password")

        if (email != ADMIN_EMAIL || password != ADMIN_PASSWORD) {
            Toast.makeText(this, "Access Denied (Admin Only)", Toast.LENGTH_LONG).show()
            finish()
        }

        button.setOnClickListener {

            val id = reportId.text.toString().toIntOrNull()
            val st = status.text.toString().uppercase()

            if (id == null || (st != "APPROVED" && st != "REJECTED")) {
                Toast.makeText(this, "Enter valid ID and status (APPROVED / REJECTED)", Toast.LENGTH_SHORT).show()
            } else {

                ReportManager.updateStatus(id, st)

                Toast.makeText(this, "Report updated to $st ✅", Toast.LENGTH_LONG).show()

                reportId.text.clear()
                status.text.clear()
                notes.text.clear()
            }
        }
    }
}