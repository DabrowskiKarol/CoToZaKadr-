package com.cotozakadr.app.domain.model

data class MovieFrameChallenge(
    val id: String,
    val imageUrl: String,
    val correctTitle: String,
    val acceptableAnswers: List<String>,
    val year: Int,
    val genres: List<String>,
    val type: ChallengeType,
    val hints: List<ChallengeHint>,
    val categoryCode: CategoryCode,
    val difficulty: DifficultyLevel,
    val frameCredit: String,
)
