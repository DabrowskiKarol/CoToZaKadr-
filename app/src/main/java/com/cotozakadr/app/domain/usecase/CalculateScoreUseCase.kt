package com.cotozakadr.app.domain.usecase

import com.cotozakadr.app.domain.model.DailyChallengeResult
import javax.inject.Inject
import kotlin.math.max

class CalculateScoreUseCase @Inject constructor() {
    operator fun invoke(isSuccess: Boolean, attemptsUsed: Int, hintsUsed: Int): DailyChallengeResultScore {
        if (!isSuccess) return DailyChallengeResultScore(0)
        val score = max(150, 1000 - (attemptsUsed - 1) * 110 - hintsUsed * 90)
        return DailyChallengeResultScore(score)
    }
}

data class DailyChallengeResultScore(val value: Int)
