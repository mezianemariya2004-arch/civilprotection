package com.example.civilprotection

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class UnitsActivity : AppCompatActivity() {

    private lateinit var adapter: UnitsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_units)

        val recycler = findViewById<RecyclerView>(R.id.unitsRecycler)
        val search = findViewById<EditText>(R.id.searchUnits)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        recycler.layoutManager = LinearLayoutManager(this)

        val units = listOf(
            Unit("Chlef Main Unit","025562752"),
            Unit("Boukadir Unit","028562086"),
            Unit("Tenes Unit","027034338"),
            Unit("Ouled Fares Unit","027767022"),
            Unit("Oued Fodda Unit","027447459"),
            Unit("El Karimia Unit","027752606"),
            Unit("Abou El Hassan Unit","027420169"),
            Unit("Tadjena Unit","027026530"),
            Unit("Beni Haoua Unit","027428074"),
            Unit("Oued Sly Unit","027753316"),
            Unit("Sobha Unit","027423023"),
            Unit("Harchoun Unit","027708568"),
            Unit("Ouled Ben Abdelkader Unit","020646887"),
            Unit("Sendjas Unit","027727094"),
            Unit("El Marsa Unit","027715080"),
            Unit("Chettia Unit","027710020"),
            Unit("Beni Rached Unit","027005755"),
            Unit("Talassa Unit","028611197"),
            Unit("Sidi Akkacha Unit","027760106"),
            Unit("El Hadjadj Unit","027702088"),
            Unit("Operational Center Chlef","027440300"),
            Unit("Operational Center East","027034114"),
            Unit("Operational Center West","028606209"),
            Unit("Operational Center Tenes","027424624"),
            Unit("Medical Emergency Unit","020644927"),
            Unit("Rescue Center","027798984")
        )

        adapter = UnitsAdapter(units)
        recycler.adapter = adapter

        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    fun callNumber(number: String){
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:$number")
        startActivity(intent)
    }
}