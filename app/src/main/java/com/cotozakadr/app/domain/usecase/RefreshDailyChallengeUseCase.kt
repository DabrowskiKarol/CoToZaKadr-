package com.cotozakadr.app.domain.usecase

import com.cotozakadr.app.domain.repository.ChallengeRepository
import javax.inject.Inject

class RefreshDailyChallengeUseCase @Inject constructor(
    private val challengeRepository: ChallengeRepository,
) {
    suspend operator fun invoke() = challengeRepository.refreshDailyChallenge()
}
