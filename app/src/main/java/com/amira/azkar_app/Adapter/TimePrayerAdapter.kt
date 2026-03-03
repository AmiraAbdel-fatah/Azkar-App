package com.amira.azkar_app.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amira.azkar_app.Model.PrayerItem
import com.amira.azkar_app.R

class TimePrayerAdapter(private val prayerList: List<PrayerItem>) :
    RecyclerView.Adapter<TimePrayerAdapter.TimePrayerViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TimePrayerAdapter.TimePrayerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.prayer_card, parent, false)
        return TimePrayerAdapter.TimePrayerViewHolder(view)


    }

    override fun onBindViewHolder(
        holder: TimePrayerViewHolder,
        position: Int
    ) {
        val item = prayerList[position]
        holder.name.text = item.name
        holder.time.text = item.time
    }

    override fun getItemCount(): Int = prayerList.size

    class TimePrayerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.PrayerName)
        val time: TextView = itemView.findViewById(R.id.prayerTime)


    }
}