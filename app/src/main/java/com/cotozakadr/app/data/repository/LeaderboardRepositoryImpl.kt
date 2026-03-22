package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.remote.FakeContentDataSource
import com.cotozakadr.app.domain.model.LeaderboardEntry
import com.cotozakadr.app.domain.repository.LeaderboardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LeaderboardRepositoryImpl @Inject constructor(
    fakeContentDataSource: FakeContentDataSource,
) : LeaderboardRepository {
    private val global = fakeContentDataSource.globalLeaderboard()
    private val friends = global.filter { it.isFriend }

    override fun observeGlobalLeaderboard(): Flow<List<LeaderboardEntry>> = flowOf(global)

    override fun observeFriendsLeaderboard(): Flow<List<LeaderboardEntry>> = flowOf(friends)
}
