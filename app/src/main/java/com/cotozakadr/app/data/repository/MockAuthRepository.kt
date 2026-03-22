package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.remote.FakeContentDataSource
import com.cotozakadr.app.domain.model.UserProfile
import com.cotozakadr.app.domain.repository.AuthRepository
import com.cotozakadr.app.domain.repository.PremiumRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockAuthRepository @Inject constructor(
    private val fakeContentDataSource: FakeContentDataSource,
    private val premiumRepository: PremiumRepository,
) : AuthRepository {
    override fun observeUserProfile(): Flow<UserProfile> = premiumRepository.observePremiumStatus()
        .map { isPremium -> fakeContentDataSource.currentUser(isPremium = isPremium) }

    override suspend fun signInWithGoogle(): Result<Unit> = Result.success(Unit)

    override suspend fun signOut() = Unit
}
