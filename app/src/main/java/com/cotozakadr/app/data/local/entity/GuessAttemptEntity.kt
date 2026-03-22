package com.cotozakadr.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "guess_attempts")
data class GuessAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val challengeId: String,
    val attemptNumber: Int,
    val guess: String,
    val isCorrect: Boolean,
    val revealedHints: Int,
)
