package com.cotozakadr.app.domain.model

data class DailyChallengeResult(
    val challengeId: String,
    val isSuccess: Boolean,
    val attemptsUsed: Int,
    val score: Int,
    val hintsUsed: Int,
)
