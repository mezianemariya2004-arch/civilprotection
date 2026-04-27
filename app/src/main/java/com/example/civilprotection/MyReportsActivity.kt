package com.example.civilprotection

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import android.content.Intent
import android.widget.ImageView
import android.view.animation.AnimationUtils

class MyReportsActivity : AppCompatActivity() {

    private fun showFilteredReports(status: String) {

        val container = findViewById<LinearLayout>(R.id.reportsContainer)
        container.removeAllViews()

        val user = UserManager.currentUser ?: return
        val reports = ReportManager.getUserReports(user.email)
            .filter { it.status.uppercase() == status }

        val animation = AnimationUtils.loadAnimation(this, R.anim.slide_fade_in)

        for (report in reports) {

            val view = layoutInflater.inflate(R.layout.item_report, container, false)

            val title = view.findViewById<TextView>(R.id.reportTitle)
            val desc = view.findViewById<TextView>(R.id.reportDesc)
            val location = view.findViewById<TextView>(R.id.reportLocation)
            val statusBadge = view.findViewById<TextView>(R.id.reportStatus)

            title.text = "Report #${report.id} - ${report.type}"
            desc.text = report.description
            location.text = "Location: ${report.location}"

            statusBadge.text = report.status

            when (report.status.uppercase()) {
                "APPROVED" -> statusBadge.setBackgroundColor(0xFF4CAF50.toInt())
                "PENDING" -> statusBadge.setBackgroundColor(0xFFFF9800.toInt())
                "REJECTED" -> statusBadge.setBackgroundColor(0xFFF44336.toInt())
            }

            view.startAnimation(animation)
            container.addView(view)
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_reports)

        val container = findViewById<LinearLayout>(R.id.reportsContainer)

        val user = UserManager.currentUser
        if (user == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        findViewById<TextView>(R.id.viewAccepted).setOnClickListener {
            showFilteredReports("APPROVED")
        }

        findViewById<TextView>(R.id.viewPending).setOnClickListener {
            showFilteredReports("PENDING")
        }

        findViewById<TextView>(R.id.viewRejected).setOnClickListener {
            showFilteredReports("REJECTED")
        }

        val reports = ReportManager.getUserReports(user.email)
        val animation = AnimationUtils.loadAnimation(this, R.anim.slide_fade_in)

        for (report in reports) {

            val view = layoutInflater.inflate(R.layout.item_report, container, false)

            val title = view.findViewById<TextView>(R.id.reportTitle)
            val desc = view.findViewById<TextView>(R.id.reportDesc)
            val location = view.findViewById<TextView>(R.id.reportLocation)
            val image = view.findViewById<ImageView>(R.id.reportImage)
            val details = view.findViewById<TextView>(R.id.viewDetails)
            val statusBadge = view.findViewById<TextView>(R.id.reportStatus)

            statusBadge.text = report.status

            when (report.status.uppercase()) {
                "APPROVED" -> statusBadge.setBackgroundColor(0xFF4CAF50.toInt())
                "PENDING" -> statusBadge.setBackgroundColor(0xFFFF9800.toInt())
                "REJECTED" -> statusBadge.setBackgroundColor(0xFFF44336.toInt())
            }

            title.text = "Report #${report.id} - ${report.type}"
            desc.text = report.description
            location.text = "Location: ${report.location}"

            if (report.imageResId != null) {
                image.setImageResource(report.imageResId!!)
                image.visibility = ImageView.VISIBLE
            }

            details.setOnClickListener {
                val intent = Intent(this, ReportDetailsActivity::class.java)
                intent.putExtra("id", report.id)
                startActivity(intent)
            }

            view.startAnimation(animation)
            container.addView(view)
        }
    }
}