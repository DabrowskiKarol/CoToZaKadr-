package com.cotozakadr.app.data.local.prefs

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.core.model.ThemeMode
import com.cotozakadr.app.domain.model.AppSettings
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "cotozakadr_settings")

@Singleton
class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private object Keys {
        val language = stringPreferencesKey("language")
        val themeMode = stringPreferencesKey("theme_mode")
        val completedOnboarding = booleanPreferencesKey("completed_onboarding")
        val premiumMockEnabled = booleanPreferencesKey("premium_mock_enabled")
    }

    val settings: Flow<AppSettings> = context.dataStore.data.map { prefs: Preferences ->
        AppSettings(
            language = AppLanguage.fromTag(prefs[Keys.language] ?: AppLanguage.SYSTEM.tag),
            themeMode = ThemeMode.fromValue(prefs[Keys.themeMode] ?: ThemeMode.DARK.name),
            hasCompletedOnboarding = prefs[Keys.completedOnboarding] ?: false,
            isPremiumMockEnabled = prefs[Keys.premiumMockEnabled] ?: false,
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[Keys.language] = language.tag }
    }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        context.dataStore.edit { it[Keys.themeMode] = themeMode.name }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { it[Keys.completedOnboarding] = completed }
    }

    suspend fun setPremiumMockEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.premiumMockEnabled] = enabled }
    }
}
