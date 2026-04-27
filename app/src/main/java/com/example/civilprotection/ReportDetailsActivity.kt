package com.example.civilprotection

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReportDetailsActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report_details)

        val id = intent.getIntExtra("id", -1)

        val report = ReportManager.getAllReports().find { it.id == id }

        val tv = findViewById<TextView>(R.id.detailsText)

        if (report != null) {
            tv.text = """
ID: ${report.id}
Type: ${report.type}
Description: ${report.description}
Status: ${report.status}
Location: ${report.location}
            """.trimIndent()
        }
    }
}