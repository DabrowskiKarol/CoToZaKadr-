package com.cotozakadr.app.presentation.rankings;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.domain.model.LeaderboardEntry;
import com.cotozakadr.app.domain.repository.LeaderboardRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/cotozakadr/app/presentation/rankings/RankingsViewModel;", "Landroidx/lifecycle/ViewModel;", "leaderboardRepository", "Lcom/cotozakadr/app/domain/repository/LeaderboardRepository;", "(Lcom/cotozakadr/app/domain/repository/LeaderboardRepository;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cotozakadr/app/presentation/rankings/RankingsUiState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "tab", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cotozakadr/app/presentation/rankings/RankingsTab;", "selectTab", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RankingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.cotozakadr.app.presentation.rankings.RankingsTab> tab = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.rankings.RankingsUiState> state = null;
    
    @javax.inject.Inject()
    public RankingsViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.LeaderboardRepository leaderboardRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.rankings.RankingsUiState> getState() {
        return null;
    }
    
    public final void selectTab(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.presentation.rankings.RankingsTab tab) {
    }
}