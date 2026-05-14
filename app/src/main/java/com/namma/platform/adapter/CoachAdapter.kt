package com.namma.platform.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.namma.platform.R
import com.namma.platform.databinding.ItemCoachBinding

class CoachAdapter(
    private val coaches: List<String>,
    private val generalCoachPosition: Int
) : RecyclerView.Adapter<CoachAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemCoachBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemCoachBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = coaches.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val coach = coaches[position]
        val ctx = holder.itemView.context
        val isGeneral = coach == "GEN" && position == generalCoachPosition

        // Stand-here marker
        holder.binding.tvStandHere.visibility = if (isGeneral) View.VISIBLE else View.INVISIBLE

        // Coach label
        holder.binding.tvCoachLabel.text = coach

        // Emoji / symbol per type
        val (emoji, bgRes, tagText) = when {
            coach == "ENG"                        -> Triple("🚂", R.drawable.bg_coach_engine,  "ENGINE")
            coach == "EOG"                        -> Triple("⚡", R.drawable.bg_coach_engine,  "EOG")
            isGeneral                             -> Triple("★", R.drawable.bg_coach_gen_highlight, "GEN")
            coach == "GEN"                        -> Triple("",  R.drawable.bg_coach_general,  "GEN")
            coach == "SL"                         -> Triple("",  R.drawable.bg_coach_sleeper,  "SL")
            coach.matches(Regex("S\\d+"))         -> Triple("",  R.drawable.bg_coach_sleeper,  "SL")
            coach.matches(Regex("[AB]\\d+"))      -> Triple("❄", R.drawable.bg_coach_ac,       "AC")
            coach == "PC"                         -> Triple("🍽", R.drawable.bg_coach_pantry,   "PAN")
            else                                  -> Triple("",  R.drawable.bg_coach_general,  coach)
        }

        holder.binding.tvCoachEmoji.text = emoji
        holder.binding.tvCoachTag.text = tagText
        holder.binding.coachCard.setBackgroundResource(bgRes)

        // Kannada label inside coach
        holder.binding.tvCoachKn.text = when {
            isGeneral             -> "ಸಾಮಾನ್ಯ"
            coach == "GEN"        -> "ಸಾಮಾ"
            coach == "SL"         -> "ಸ್ಲೀ"
            coach.startsWith("S") -> coach
            coach.startsWith("A") -> "AC"
            coach.startsWith("B") -> "AC"
            coach == "ENG"        -> "ಇಂಜಿ"
            coach == "EOG"        -> "EOG"
            else                  -> coach
        }
    }
}
