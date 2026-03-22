package com.cotozakadr.app.domain.usecase

import com.cotozakadr.app.domain.model.DailyChallengeResult
import com.cotozakadr.app.domain.repository.ChallengeRepository
import javax.inject.Inject

class SubmitDailyChallengeResultUseCase @Inject constructor(
    private val challengeRepository: ChallengeRepository,
) {
    suspend operator fun invoke(result: DailyChallengeResult) {
        challengeRepository.submitDailyResult(result)
    }
}
