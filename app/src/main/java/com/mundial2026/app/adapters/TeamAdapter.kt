package com.mundial2026.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.mundial2026.app.R
import com.mundial2026.app.models.Team

class TeamAdapter(
    private var teams: List<Team>,
    private val onTeamClick: (Team) -> Unit
) : RecyclerView.Adapter<TeamAdapter.TeamViewHolder>() {

    class TeamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFlag: ImageView = itemView.findViewById(R.id.imgFlag)
        val tvTeamName: TextView = itemView.findViewById(R.id.tvTeamName)
        val tvConfederation: TextView = itemView.findViewById(R.id.tvConfederation)
        val tvRanking: TextView = itemView.findViewById(R.id.tvRanking)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_team, parent, false)
        return TeamViewHolder(view)
    }

    override fun onBindViewHolder(holder: TeamViewHolder, position: Int) {
        val team = teams[position]

        holder.tvTeamName.text = team.name
        holder.tvConfederation.text = team.confederation
        holder.tvRanking.text = "FIFA #${team.fifaRanking}"

        Glide.with(holder.itemView.context)
            .load(team.flagUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .placeholder(R.drawable.ic_flag_placeholder)
            .error(R.drawable.ic_flag_placeholder)
            .into(holder.imgFlag)

        holder.itemView.setOnClickListener { onTeamClick(team) }
    }

    override fun getItemCount(): Int = teams.size

    fun updateTeams(newTeams: List<Team>) {
        teams = newTeams
        notifyDataSetChanged()
    }
}
