package com.cotozakadr.app.presentation.rankings;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.domain.model.LeaderboardEntry;
import com.cotozakadr.app.domain.repository.LeaderboardRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/cotozakadr/app/presentation/rankings/RankingsTab;", "", "(Ljava/lang/String;I)V", "GLOBAL", "FRIENDS", "WEEKLY", "MONTHLY", "app_debug"})
public enum RankingsTab {
    /*public static final*/ GLOBAL /* = new GLOBAL() */,
    /*public static final*/ FRIENDS /* = new FRIENDS() */,
    /*public static final*/ WEEKLY /* = new WEEKLY() */,
    /*public static final*/ MONTHLY /* = new MONTHLY() */;
    
    RankingsTab() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.cotozakadr.app.presentation.rankings.RankingsTab> getEntries() {
        return null;
    }
}