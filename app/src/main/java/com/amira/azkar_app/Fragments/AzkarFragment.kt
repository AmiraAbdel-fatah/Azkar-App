package com.amira.azkar_app.Fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amira.azkar_app.Adapter.AzkarAdapter
import com.amira.azkar_app.Model.azkarData
import com.amira.azkar_app.R

class AzkarFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_azkar, container, false)
        val azkarRecyclerView = view.findViewById<RecyclerView>(R.id.recyclerAzkar)
        azkarRecyclerView.layoutManager = LinearLayoutManager(context)
        azkarRecyclerView.adapter = AzkarAdapter(azkarData.itemlist)
        return view

    }
}