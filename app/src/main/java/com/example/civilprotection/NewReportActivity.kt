package com.example.civilprotection

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.osmdroid.config.Configuration
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.events.MapEventsReceiver

class NewReportActivity : AppCompatActivity() {

    private lateinit var map: MapView
    private lateinit var lat: EditText
    private lateinit var lng: EditText
    private lateinit var advice: TextView

    private lateinit var marker: Marker

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().load(this, getSharedPreferences("osm", MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName
        setContentView(R.layout.activity_new_report)

        map = findViewById(R.id.map)
        lat = findViewById(R.id.etLatitude)
        lng = findViewById(R.id.etLongitude)
        advice = findViewById(R.id.tvAdvice)

        val spinnerCrisis = findViewById<Spinner>(R.id.spinnerCrisis)
        val description = findViewById<EditText>(R.id.etDescription)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        map.setMultiTouchControls(true)

        val startPoint = GeoPoint(35.7, -0.6)
        map.controller.setZoom(10.0)
        map.controller.setCenter(startPoint)

        marker = Marker(map)
        marker.position = startPoint
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        map.overlays.add(marker)

        lat.setText(startPoint.latitude.toString())
        lng.setText(startPoint.longitude.toString())

        val mapEventsReceiver = object : MapEventsReceiver {

            override fun singleTapConfirmedHelper(p: GeoPoint?): Boolean {
                if (p != null) {
                    marker.position = p
                    map.invalidate()

                    lat.setText(p.latitude.toString())
                    lng.setText(p.longitude.toString())
                }
                return true
            }

            override fun longPressHelper(p: GeoPoint?): Boolean {
                return false
            }
        }

        val overlay = MapEventsOverlay(mapEventsReceiver)
        map.overlays.add(overlay)

        setupSpinners()

        btnSubmit.setOnClickListener {

            val type = spinnerCrisis.selectedItem.toString()
            val desc = description.text.toString()

            if (desc.isEmpty()) {
                Toast.makeText(this, "Please add description", Toast.LENGTH_SHORT).show()
            } else {
                ReportManager.addReport(type, desc)
                Toast.makeText(this, "Report submitted successfully ✅", Toast.LENGTH_LONG).show()
                finish()
            }
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun setupSpinners() {
        val crisisTypes = arrayOf(
            "Fire", "Accident", "Flood", "Earthquake",
            "Gas Leak", "Medical Emergency", "Violence", "Explosion", "Others"
        )

        val spinnerCrisis = findViewById<Spinner>(R.id.spinnerCrisis)
        val spinnerDetails = findViewById<Spinner>(R.id.spinnerDetails)

        spinnerCrisis.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, crisisTypes)

        spinnerCrisis.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {

                val selected = crisisTypes[position]

                val details = when (selected) {
                    "Fire" -> arrayOf("Forest Fire", "Building Fire", "Car Fire", "Others")
                    "Accident" -> arrayOf("Car", "Motorcycle", "Truck", "Others")
                    "Flood" -> arrayOf("Urban", "River", "Coastal", "Others")
                    else -> arrayOf("General", "Others")
                }

                spinnerDetails.adapter = ArrayAdapter(this@NewReportActivity, android.R.layout.simple_spinner_dropdown_item, details)

                updateAdvice(selected)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun updateAdvice(type: String) {
        val text = when (type) {
            "Fire" -> "Stay away from flames and avoid smoke."
            "Flood" -> "Move to higher ground immediately."
            "Accident" -> "Check injuries and call emergency."
            else -> "Stay calm and wait for help."
        }

        advice.text = text
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
    }
}