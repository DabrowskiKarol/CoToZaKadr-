package com.cotozakadr.app.presentation.rankings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.domain.model.LeaderboardEntry
import com.cotozakadr.app.domain.repository.LeaderboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class RankingsViewModel @Inject constructor(
    leaderboardRepository: LeaderboardRepository,
) : ViewModel() {
    private val tab = MutableStateFlow(RankingsTab.GLOBAL)

    val state: StateFlow<RankingsUiState> = combine(
        leaderboardRepository.observeGlobalLeaderboard(),
        leaderboardRepository.observeFriendsLeaderboard(),
        tab,
    ) { global, friends, currentTab ->
        RankingsUiState(global = global, friends = friends, selectedTab = currentTab)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RankingsUiState())

    fun selectTab(tab: RankingsTab) {
        this.tab.value = tab
    }
}

enum class RankingsTab { GLOBAL, FRIENDS, WEEKLY, MONTHLY }

data class RankingsUiState(
    val global: List<LeaderboardEntry> = emptyList(),
    val friends: List<LeaderboardEntry> = emptyList(),
    val selectedTab: RankingsTab = RankingsTab.GLOBAL,
)
