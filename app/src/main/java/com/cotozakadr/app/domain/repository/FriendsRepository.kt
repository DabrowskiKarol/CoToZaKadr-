package com.cotozakadr.app.domain.repository

import com.cotozakadr.app.domain.model.Friend
import kotlinx.coroutines.flow.Flow

interface FriendsRepository {
    fun observeFriends(): Flow<List<Friend>>
    suspend fun addFriend(username: String): Result<Unit>
}
