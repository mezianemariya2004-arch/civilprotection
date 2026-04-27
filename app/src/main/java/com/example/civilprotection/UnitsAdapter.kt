package com.example.civilprotection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UnitsAdapter(private val units: List<Unit>) :
    RecyclerView.Adapter<UnitsAdapter.Holder>() {

    private var filteredList = units

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.unitName)
        val phone: TextView = view.findViewById(R.id.unitPhone)
        val call: ImageButton = view.findViewById(R.id.callBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_unit, parent, false)
        return Holder(view)
    }

    override fun getItemCount(): Int = filteredList.size

    override fun onBindViewHolder(holder: Holder, position: Int) {

        val unit = filteredList[position]

        holder.name.text = unit.name
        holder.phone.text = unit.phone

        holder.call.setOnClickListener {
            val context = holder.itemView.context
            if (context is UnitsActivity) {
                context.callNumber(unit.phone)
            }
        }
    }

    fun filter(text: String){
        filteredList = if(text.isEmpty()){
            units
        } else {
            units.filter {
                it.name.contains(text, true)
            }
        }
        notifyDataSetChanged()
    }
}