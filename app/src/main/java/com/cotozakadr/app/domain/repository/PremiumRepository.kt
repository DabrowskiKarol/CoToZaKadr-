package com.cotozakadr.app.domain.repository

import kotlinx.coroutines.flow.Flow

interface PremiumRepository {
    fun observePremiumStatus(): Flow<Boolean>
    suspend fun restorePurchases(): Result<Unit>
}
