package com.cotozakadr.app.data.repository

import com.cotozakadr.app.domain.repository.PremiumRepository
import com.cotozakadr.app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PremiumRepositoryImpl @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : PremiumRepository {
    override fun observePremiumStatus(): Flow<Boolean> = settingsRepository.observeSettings().map { it.isPremiumMockEnabled }

    override suspend fun restorePurchases(): Result<Unit> = Result.success(Unit)
}
