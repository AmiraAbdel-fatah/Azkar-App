package com.amira.azkar_app.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amira.azkar_app.Model.item
import com.amira.azkar_app.R

class AzkarAdapter(private val item: List<item>) :
    RecyclerView.Adapter<AzkarAdapter.AzkarViewHolder>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AzkarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.azkar_card, parent, false)
        return AzkarViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: AzkarViewHolder,
        position: Int
    ) {
        val item = item[position]
        holder.image.setImageResource(item.image)
        holder.name.text = item.name
    }

    override fun getItemCount(): Int = item.size


    class AzkarViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.image)
        val name: TextView = view.findViewById(R.id.imageName)
    }
}