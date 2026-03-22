package com.cotozakadr.app.domain.repository

import com.cotozakadr.app.domain.model.DailyChallengeResult
import com.cotozakadr.app.domain.model.GuessAttempt
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import kotlinx.coroutines.flow.Flow

interface ChallengeRepository {
    fun observeDailyChallenge(): Flow<MovieFrameChallenge?>
    suspend fun refreshDailyChallenge()
    suspend fun getChallengeById(id: String): MovieFrameChallenge?
    suspend fun submitDailyResult(result: DailyChallengeResult)
    fun observeLatestResult(): Flow<DailyChallengeResult?>
    suspend fun getPlayedChallengeIds(): Set<String>
    suspend fun saveGuessAttempt(attempt: GuessAttempt)
}
