package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.remote.FakeContentDataSource
import com.cotozakadr.app.domain.model.Friend
import com.cotozakadr.app.domain.repository.FriendsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FriendsRepositoryImpl @Inject constructor(
    fakeContentDataSource: FakeContentDataSource,
) : FriendsRepository {
    private val friends = MutableStateFlow(fakeContentDataSource.friends())

    override fun observeFriends(): Flow<List<Friend>> = friends.asStateFlow()

    override suspend fun addFriend(username: String): Result<Unit> {
        if (username.isBlank()) return Result.failure(IllegalArgumentException("blank"))
        friends.value = friends.value + Friend(
            id = username.lowercase(),
            username = username,
            avatarUrl = null,
            currentStreak = 1,
            bestStreak = 1,
            totalScore = 100,
        )
        return Result.success(Unit)
    }
}
