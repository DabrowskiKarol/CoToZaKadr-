package com.cotozakadr.app.domain.model

data class GuessAttempt(
    val challengeId: String,
    val attemptNumber: Int,
    val guess: String,
    val isCorrect: Boolean,
    val revealedHints: Int,
)
