package com.cotozakadr.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "played_challenges")
data class PlayedChallengeEntity(
    @PrimaryKey val challengeId: String,
    val isSuccess: Boolean,
    val attemptsUsed: Int,
    val score: Int,
    val hintsUsed: Int,
    val playedAt: Long,
)
