package com.cotozakadr.app.domain.repository

import com.cotozakadr.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun observeUserProfile(): Flow<UserProfile>
    suspend fun signInWithGoogle(): Result<Unit>
    suspend fun signOut()
}
