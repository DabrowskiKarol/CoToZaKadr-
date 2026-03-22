package com.cotozakadr.app.data

import com.cotozakadr.app.data.local.entity.ChallengeEntity
import com.cotozakadr.app.data.local.entity.GuessAttemptEntity
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity
import com.cotozakadr.app.domain.model.ChallengeHint
import com.cotozakadr.app.domain.model.ChallengeType
import com.cotozakadr.app.domain.model.DailyChallengeResult
import com.cotozakadr.app.domain.model.DifficultyLevel
import com.cotozakadr.app.domain.model.GuessAttempt
import com.cotozakadr.app.domain.model.HintType
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.domain.model.CategoryCode

fun MovieFrameChallenge.toEntity(isDaily: Boolean = false): ChallengeEntity = ChallengeEntity(
    id = id,
    imageUrl = imageUrl,
    correctTitle = correctTitle,
    acceptableAnswers = acceptableAnswers.joinToString("|"),
    year = year,
    genres = genres.joinToString("|"),
    type = type.name,
    hintsJson = hints.joinToString("|") { "${it.type.name}:${it.value}" },
    categoryCode = categoryCode.name,
    difficulty = difficulty.name,
    frameCredit = frameCredit,
    isDaily = isDaily,
)

fun ChallengeEntity.toDomain(): MovieFrameChallenge = MovieFrameChallenge(
    id = id,
    imageUrl = imageUrl,
    correctTitle = correctTitle,
    acceptableAnswers = acceptableAnswers.split("|").filter { it.isNotBlank() },
    year = year,
    genres = genres.split("|").filter { it.isNotBlank() },
    type = ChallengeType.valueOf(type),
    hints = hintsJson.split("|").filter { it.contains(":") }.map {
        val (kind, value) = it.split(":", limit = 2)
        ChallengeHint(HintType.valueOf(kind), value)
    },
    categoryCode = CategoryCode.valueOf(categoryCode),
    difficulty = DifficultyLevel.valueOf(difficulty),
    frameCredit = frameCredit,
)

fun DailyChallengeResult.toEntity(): PlayedChallengeEntity = PlayedChallengeEntity(
    challengeId = challengeId,
    isSuccess = isSuccess,
    attemptsUsed = attemptsUsed,
    score = score,
    hintsUsed = hintsUsed,
    playedAt = System.currentTimeMillis(),
)

fun PlayedChallengeEntity.toDomain(): DailyChallengeResult = DailyChallengeResult(
    challengeId = challengeId,
    isSuccess = isSuccess,
    attemptsUsed = attemptsUsed,
    score = score,
    hintsUsed = hintsUsed,
)

fun GuessAttempt.toEntity(): GuessAttemptEntity = GuessAttemptEntity(
    challengeId = challengeId,
    attemptNumber = attemptNumber,
    guess = guess,
    isCorrect = isCorrect,
    revealedHints = revealedHints,
)
