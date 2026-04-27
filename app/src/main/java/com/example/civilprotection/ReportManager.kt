package com.example.civilprotection

object ReportManager {

    data class Report(
        val id: Int,
        val userEmail: String,
        val type: String,
        val description: String,
        val location: String = "Unknown location",
        val imageResId: Int? = null,
        var status: String = "PENDING"
    )

    private val reports = mutableListOf<Report>()
    private var idCounter = 1

    fun addReport(type: String, description: String) {
        val user = UserManager.currentUser ?: return

        val report = Report(
            id = idCounter++,
            userEmail = user.email,
            type = type,
            description = description,
            location = "Lat/Lng selected",
            imageResId = null
        )

        reports.add(report)
    }

    fun getUserReports(email: String): List<Report> {
        return reports.filter { it.userEmail == email }
    }

    fun getAllReports(): List<Report> {
        return reports
    }

    fun updateStatus(id: Int, newStatus: String) {
        reports.find { it.id == id }?.status = newStatus
    }
}