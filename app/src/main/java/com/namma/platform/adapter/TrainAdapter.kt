package com.namma.platform.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.namma.platform.R
import com.namma.platform.databinding.ItemTrainBinding
import com.namma.platform.model.Train

class TrainAdapter(
    private val trains: List<Train>,
    private val onSpeakClick: (Train) -> Unit
) : RecyclerView.Adapter<TrainAdapter.ViewHolder>() {

    private var speakingTrainId: String? = null

    inner class ViewHolder(val binding: ItemTrainBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemTrainBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = trains.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val train = trains[position]
        val ctx = holder.itemView.context

        // Train name
        holder.binding.tvTrainNameKn.text = train.kannadaName
        holder.binding.tvTrainNameEn.text = train.trainName
        holder.binding.tvTrainNumber.text = "Train #${train.trainNumber}"

        // Destination
        holder.binding.tvDestKn.text = train.kannadaDestination
        holder.binding.tvDestEn.text = train.destination

        // Platform
        holder.binding.tvPlatformNum.text = train.platform.toString()

        // Time
        holder.binding.tvArrivalTime.text = train.arrivalTime
        holder.binding.tvDepartureTime.text = train.departureTime

        // Status
        if (train.status == "On Time") {
            holder.binding.tvStatus.text = "✓ ಸಮಯಕ್ಕೆ ಸರಿ"
            holder.binding.tvStatus.setBackgroundResource(R.drawable.bg_status_ontime)
        } else {
            holder.binding.tvStatus.text = "⚠ ${train.status}"
            holder.binding.tvStatus.setBackgroundResource(R.drawable.bg_status_late)
        }

        // Coach layout
        val coachAdapter = CoachAdapter(train.coachSequence, train.generalCoachPosition)
        holder.binding.rvCoaches.apply {
            layoutManager = LinearLayoutManager(ctx, LinearLayoutManager.HORIZONTAL, false)
            adapter = coachAdapter
            isNestedScrollingEnabled = false
        }

        // Speak button
        val isSpeaking = speakingTrainId == train.trainNumber
        holder.binding.btnSpeak.setBackgroundResource(
            if (isSpeaking) R.drawable.bg_speak_active else R.drawable.bg_speak_btn
        )
        holder.binding.tvSpeakLabel.text = if (isSpeaking) "⏹  ನಿಲ್ಲಿಸಿ" else "🔊  ಕನ್ನಡದಲ್ಲಿ ಕೇಳಿ"
        holder.binding.tvSpeakLabel.setTextColor(
            if (isSpeaking) ctx.getColor(R.color.white) else ctx.getColor(R.color.yellow_bright)
        )
        holder.binding.btnSpeak.setOnClickListener { onSpeakClick(train) }
    }

    fun setSpeakingTrain(trainId: String?) {
        speakingTrainId = trainId
        notifyDataSetChanged()
    }
}
