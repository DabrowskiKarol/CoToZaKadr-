package com.cotozakadr.app.domain.model

data class Category(
    val id: String,
    val code: CategoryCode,
    val challengeCount: Int,
    val isPremium: Boolean,
    val coverImageUrl: String,
    val accentHex: String,
    val description: String,
)
