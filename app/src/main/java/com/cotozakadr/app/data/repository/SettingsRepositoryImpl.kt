package com.cotozakadr.app.data.repository

import com.cotozakadr.app.data.local.prefs.SettingsDataStore
import com.cotozakadr.app.domain.model.AppSettings
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.core.model.ThemeMode
import com.cotozakadr.app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val settingsDataStore: SettingsDataStore,
) : SettingsRepository {
    override fun observeSettings(): Flow<AppSettings> = settingsDataStore.settings

    override suspend fun updateLanguage(language: AppLanguage) = settingsDataStore.setLanguage(language)

    override suspend fun updateThemeMode(themeMode: ThemeMode) = settingsDataStore.setThemeMode(themeMode)

    override suspend fun setOnboardingCompleted(completed: Boolean) = settingsDataStore.setOnboardingCompleted(completed)

    override suspend fun setPremiumMockEnabled(enabled: Boolean) = settingsDataStore.setPremiumMockEnabled(enabled)
}
