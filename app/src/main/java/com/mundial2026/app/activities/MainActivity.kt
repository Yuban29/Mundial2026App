package com.mundial2026.app.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.mundial2026.app.adapters.TeamAdapter
import com.mundial2026.app.databinding.ActivityMainBinding
import com.mundial2026.app.models.Team
import com.mundial2026.app.models.TeamRepository

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TeamAdapter
    private var allTeams: List<Team> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = ""

        allTeams = TeamRepository.getTeams()
        setupRecyclerView()
        setupSearch()
        setupConfederationFilter()
    }

    private fun setupRecyclerView() {
        adapter = TeamAdapter(allTeams) { team ->
            val intent = Intent(this, TeamDetailActivity::class.java)
            intent.putExtra(TeamDetailActivity.EXTRA_TEAM, team)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
            setHasFixedSize(true)
        }

        binding.tvTotalTeams.text = "${allTeams.size} equipos clasificados"
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filterTeams(s.toString())
            }
        })
    }

    private fun setupConfederationFilter() {
        val buttons = mapOf(
            binding.btnAll to null,
            binding.btnConmebol to "CONMEBOL",
            binding.btnUefa to "UEFA",
            binding.btnConcacaf to "CONCACAF",
            binding.btnCaf to "CAF",
            binding.btnAfc to "AFC"
        )

        buttons.forEach { (button, confederation) ->
            button.setOnClickListener {
                buttons.keys.forEach { btn ->
                    btn.isSelected = false
                }
                button.isSelected = true
                filterByConfederation(confederation)
            }
        }

        binding.btnAll.isSelected = true
    }

    private fun filterByConfederation(confederation: String?) {
        val filtered = if (confederation == null) allTeams
        else allTeams.filter { it.confederation == confederation }
        adapter.updateTeams(filtered)
        updateEmptyState(filtered)
        binding.tvTotalTeams.text = "${filtered.size} equipos"
    }

    private fun filterTeams(query: String) {
        val filtered = allTeams.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.confederation.contains(query, ignoreCase = true)
        }
        adapter.updateTeams(filtered)
        updateEmptyState(filtered)
    }

    private fun updateEmptyState(teams: List<Team>) {
        if (teams.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.tvEmpty.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.tvEmpty.visibility = View.GONE
        }
    }
}
