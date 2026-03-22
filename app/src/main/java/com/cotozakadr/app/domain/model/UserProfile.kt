package com.cotozakadr.app.domain.model

data class UserProfile(
    val id: String,
    val username: String,
    val avatarUrl: String?,
    val isPremium: Boolean,
    val languageTag: String,
    val stats: UserStats,
)
