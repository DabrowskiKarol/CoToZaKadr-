package com.cotozakadr.app.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.domain.repository.AuthRepository
import com.cotozakadr.app.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingUiState())
    val state: StateFlow<OnboardingUiState> = _state.asStateFlow()

    fun selectLanguage(language: AppLanguage) {
        _state.update { it.copy(selectedLanguage = language) }
    }

    fun completeOnboarding(signIn: Boolean, onCompleted: () -> Unit) {
        viewModelScope.launch {
            settingsRepository.updateLanguage(_state.value.selectedLanguage)
            settingsRepository.setOnboardingCompleted(true)
            if (signIn) authRepository.signInWithGoogle()
            onCompleted()
        }
    }
}

data class OnboardingUiState(
    val selectedLanguage: AppLanguage = AppLanguage.ENGLISH,
)
