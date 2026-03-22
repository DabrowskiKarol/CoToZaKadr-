package com.cotozakadr.app.domain.model

data class LeaderboardEntry(
    val rank: Int,
    val userId: String,
    val username: String,
    val score: Int,
    val streak: Int,
    val avatarUrl: String?,
    val isFriend: Boolean,
)
