package com.namma.platform.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.namma.platform.databinding.ItemStationBinding
import com.namma.platform.model.Station

class StationAdapter(
    private var stations: List<Station>,
    private val onClick: (Station) -> Unit
) : RecyclerView.Adapter<StationAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemStationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemStationBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = stations.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = stations[position]
        holder.binding.tvStationKn.text = s.kannadaName
        holder.binding.tvStationEn.text = s.name
        holder.binding.tvStationCode.text = s.id
        holder.binding.tvPlatformCount.text = "${s.platforms} PF"
        holder.itemView.setOnClickListener { onClick(s) }
    }

    fun updateList(list: List<Station>) {
        stations = list
        notifyDataSetChanged()
    }
}
