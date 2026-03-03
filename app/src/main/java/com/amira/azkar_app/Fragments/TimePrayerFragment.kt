package com.amira.azkar_app.Fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amira.azkar_app.Adapter.TimePrayerAdapter
import com.amira.azkar_app.Model.PrayerData
import com.amira.azkar_app.R

class TimePrayerFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_time_prayer, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerTimePrayer)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = TimePrayerAdapter(PrayerData.prayerList)
        return view

    }
}