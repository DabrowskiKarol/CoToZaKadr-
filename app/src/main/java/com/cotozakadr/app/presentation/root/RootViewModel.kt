package com.cotozakadr.app.presentation.root

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.core.localization.LocaleManager
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.domain.model.AppSettings
import com.cotozakadr.app.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class RootViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val localeManager: LocaleManager,
) : ViewModel() {
    val settings: StateFlow<AppSettings> = settingsRepository.observeSettings().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppSettings(
            language = AppLanguage.SYSTEM,
            themeMode = com.cotozakadr.app.core.model.ThemeMode.DARK,
            hasCompletedOnboarding = false,
            isPremiumMockEnabled = false,
        ),
    )

    fun syncLocale(language: AppLanguage) {
        localeManager.applyLanguage(language)
    }
}
