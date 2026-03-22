package com.cotozakadr.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "challenge_cache")
data class ChallengeEntity(
    @PrimaryKey val id: String,
    val imageUrl: String,
    val correctTitle: String,
    val acceptableAnswers: String,
    val year: Int,
    val genres: String,
    val type: String,
    val hintsJson: String,
    val categoryCode: String,
    val difficulty: String,
    val frameCredit: String,
    val isDaily: Boolean,
)
