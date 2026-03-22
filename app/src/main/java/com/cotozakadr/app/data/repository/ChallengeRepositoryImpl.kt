package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.local.dao.ChallengeDao
import com.cotozakadr.app.data.local.dao.GuessAttemptDao
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao
import com.cotozakadr.app.data.toDomain
import com.cotozakadr.app.data.toEntity
import com.cotozakadr.app.data.remote.FakeContentDataSource
import com.cotozakadr.app.domain.model.DailyChallengeResult
import com.cotozakadr.app.domain.model.GuessAttempt
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.domain.repository.ChallengeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChallengeRepositoryImpl @Inject constructor(
    private val fakeContentDataSource: FakeContentDataSource,
    private val challengeDao: ChallengeDao,
    private val playedChallengeDao: PlayedChallengeDao,
    private val guessAttemptDao: GuessAttemptDao,
) : ChallengeRepository {

    override fun observeDailyChallenge(): Flow<MovieFrameChallenge?> = challengeDao.observeDailyChallenge().map { it?.toDomain() }

    override suspend fun refreshDailyChallenge() {
        val daily = fakeContentDataSource.dailyChallenges().first()
        val all = fakeContentDataSource.dailyChallenges().mapIndexed { index, challenge ->
            challenge.toEntity(isDaily = index == 0)
        }
        challengeDao.insertAll(all)
        challengeDao.insertAll(listOf(daily.toEntity(isDaily = true)))
    }

    override suspend fun getChallengeById(id: String): MovieFrameChallenge? = challengeDao.getChallengeById(id)?.toDomain()

    override suspend fun submitDailyResult(result: DailyChallengeResult) {
        playedChallengeDao.insert(result.toEntity())
    }

    override fun observeLatestResult(): Flow<DailyChallengeResult?> = playedChallengeDao.observeLatestResult().map { it?.toDomain() }

    override suspend fun getPlayedChallengeIds(): Set<String> = playedChallengeDao.getPlayedChallengeIds().toSet()

    override suspend fun saveGuessAttempt(attempt: GuessAttempt) {
        guessAttemptDao.insert(attempt.toEntity())
    }
}
