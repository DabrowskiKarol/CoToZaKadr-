package com.cotozakadr.app.domain.model

data class Friend(
    val id: String,
    val username: String,
    val avatarUrl: String?,
    val currentStreak: Int,
    val bestStreak: Int,
    val totalScore: Int,
)
