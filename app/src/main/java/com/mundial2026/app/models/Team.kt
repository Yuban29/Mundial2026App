package com.mundial2026.app.models

import java.io.Serializable

data class Team(
    val id: Int,
    val name: String,
    val flagUrl: String,
    val confederation: String,
    val group: String,
    val fifaRanking: Int,
    val coach: String,
    val stadium: String,
    val bestResult: String,
    val playersStar: String,
    val qualified: String,
    val description: String
) : Serializable
