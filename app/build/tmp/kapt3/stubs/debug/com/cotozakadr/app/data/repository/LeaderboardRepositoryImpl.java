package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.model.LeaderboardEntry;
import com.cotozakadr.app.domain.repository.LeaderboardRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\nH\u0016J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/cotozakadr/app/data/repository/LeaderboardRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/LeaderboardRepository;", "fakeContentDataSource", "Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "(Lcom/cotozakadr/app/data/remote/FakeContentDataSource;)V", "friends", "", "Lcom/cotozakadr/app/domain/model/LeaderboardEntry;", "global", "observeFriendsLeaderboard", "Lkotlinx/coroutines/flow/Flow;", "observeGlobalLeaderboard", "app_debug"})
public final class LeaderboardRepositoryImpl implements com.cotozakadr.app.domain.repository.LeaderboardRepository {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.cotozakadr.app.domain.model.LeaderboardEntry> global = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.cotozakadr.app.domain.model.LeaderboardEntry> friends = null;
    
    @javax.inject.Inject()
    public LeaderboardRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.cotozakadr.app.domain.model.LeaderboardEntry>> observeGlobalLeaderboard() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.cotozakadr.app.domain.model.LeaderboardEntry>> observeFriendsLeaderboard() {
        return null;
    }
}