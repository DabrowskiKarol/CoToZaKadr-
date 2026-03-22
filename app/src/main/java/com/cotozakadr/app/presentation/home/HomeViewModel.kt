package com.cotozakadr.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.domain.model.Category
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.domain.model.UserProfile
import com.cotozakadr.app.domain.repository.AuthRepository
import com.cotozakadr.app.domain.repository.CategoryRepository
import com.cotozakadr.app.domain.repository.ChallengeRepository
import com.cotozakadr.app.domain.repository.PremiumRepository
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    challengeRepository: ChallengeRepository,
    categoryRepository: CategoryRepository,
    authRepository: AuthRepository,
    premiumRepository: PremiumRepository,
    private val refreshDailyChallengeUseCase: RefreshDailyChallengeUseCase,
) : ViewModel() {

    val state: StateFlow<HomeUiState> = combine(
        challengeRepository.observeDailyChallenge(),
        categoryRepository.observeCategories(),
        authRepository.observeUserProfile(),
        premiumRepository.observePremiumStatus(),
    ) { challenge, categories, profile, isPremium ->
        HomeUiState(
            dailyChallenge = challenge,
            categories = categories.take(6),
            profile = profile,
            isPremium = isPremium,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(),
    )

    init {
        viewModelScope.launch { refreshDailyChallengeUseCase() }
    }
}

data class HomeUiState(
    val dailyChallenge: MovieFrameChallenge? = null,
    val categories: List<Category> = emptyList(),
    val profile: UserProfile? = null,
    val isPremium: Boolean = false,
)
