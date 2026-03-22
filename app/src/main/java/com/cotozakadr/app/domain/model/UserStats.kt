package com.cotozakadr.app.domain.model

data class UserStats(
    val currentStreak: Int,
    val bestStreak: Int,
    val totalWins: Int,
    val totalGames: Int,
    val averageScore: Int,
)
