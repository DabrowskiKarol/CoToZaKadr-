package com.cotozakadr.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.core.model.ThemeMode
import com.cotozakadr.app.domain.model.AppSettings
import com.cotozakadr.app.domain.model.UserProfile
import com.cotozakadr.app.domain.repository.AuthRepository
import com.cotozakadr.app.domain.repository.PremiumRepository
import com.cotozakadr.app.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val settingsRepository: SettingsRepository,
    private val premiumRepository: PremiumRepository,
) : ViewModel() {
    val state: StateFlow<ProfileUiState> = combine(
        authRepository.observeUserProfile(),
        settingsRepository.observeSettings(),
        premiumRepository.observePremiumStatus(),
    ) { profile, settings, isPremium ->
        ProfileUiState(profile = profile, settings = settings, isPremium = isPremium)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())

    fun updateLanguage(language: AppLanguage) {
        viewModelScope.launch { settingsRepository.updateLanguage(language) }
    }

    fun updateTheme(themeMode: ThemeMode) {
        viewModelScope.launch { settingsRepository.updateThemeMode(themeMode) }
    }

    fun togglePremium(enabled: Boolean) {
        viewModelScope.launch { settingsRepository.setPremiumMockEnabled(enabled) }
    }

    fun restorePurchases() {
        viewModelScope.launch { premiumRepository.restorePurchases() }
    }

    fun logout() {
        viewModelScope.launch { authRepository.signOut() }
    }
}

data class ProfileUiState(
    val profile: UserProfile? = null,
    val settings: AppSettings = AppSettings(
        language = AppLanguage.SYSTEM,
        themeMode = ThemeMode.DARK,
        hasCompletedOnboarding = true,
        isPremiumMockEnabled = false,
    ),
    val isPremium: Boolean = false,
)
