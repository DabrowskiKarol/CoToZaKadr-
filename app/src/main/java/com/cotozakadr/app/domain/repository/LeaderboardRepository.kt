package com.cotozakadr.app.domain.repository

import com.cotozakadr.app.domain.model.LeaderboardEntry
import kotlinx.coroutines.flow.Flow

interface LeaderboardRepository {
    fun observeGlobalLeaderboard(): Flow<List<LeaderboardEntry>>
    fun observeFriendsLeaderboard(): Flow<List<LeaderboardEntry>>
}
