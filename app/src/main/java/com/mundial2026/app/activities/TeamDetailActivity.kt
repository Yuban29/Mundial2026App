package com.mundial2026.app.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.mundial2026.app.databinding.ActivityTeamDetailBinding
import com.mundial2026.app.models.Team

class TeamDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TEAM = "extra_team"
    }

    private lateinit var binding: ActivityTeamDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTeamDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val team = intent.getSerializableExtra(EXTRA_TEAM) as? Team
        if (team != null) {
            setupToolbar(team)
            displayTeamDetails(team)
        } else {
            finish()
        }
    }

    private fun setupToolbar(team: Team) {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = team.name
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
        binding.collapsingToolbar.title = team.name
    }

    private fun displayTeamDetails(team: Team) {
        Glide.with(this)
            .load(team.flagUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(binding.imgFlagDetail)

        binding.tvTeamNameDetail.text = team.name
        binding.tvConfederationDetail.text = team.confederation
        binding.tvGroupDetail.text = "Grupo ${team.group}"
        binding.tvRankingDetail.text = "FIFA #${team.fifaRanking}"
        binding.tvCoachDetail.text = team.coach
        binding.tvStadiumDetail.text = team.stadium
        binding.tvBestResultDetail.text = team.bestResult
        binding.tvStarsDetail.text = team.playersStar
        binding.tvQualifiedDetail.text = team.qualified
        binding.tvDescriptionDetail.text = team.description
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
