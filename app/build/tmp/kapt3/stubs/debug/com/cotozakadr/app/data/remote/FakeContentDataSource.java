package com.cotozakadr.app.data.remote;

import com.cotozakadr.app.domain.model.Category;
import com.cotozakadr.app.domain.model.CategoryCode;
import com.cotozakadr.app.domain.model.ChallengeHint;
import com.cotozakadr.app.domain.model.ChallengeType;
import com.cotozakadr.app.domain.model.DifficultyLevel;
import com.cotozakadr.app.domain.model.Friend;
import com.cotozakadr.app.domain.model.HintType;
import com.cotozakadr.app.domain.model.LeaderboardEntry;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import com.cotozakadr.app.domain.model.UserProfile;
import com.cotozakadr.app.domain.model.UserStats;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a8\u0006\u0010"}, d2 = {"Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "", "()V", "categories", "", "Lcom/cotozakadr/app/domain/model/Category;", "currentUser", "Lcom/cotozakadr/app/domain/model/UserProfile;", "isPremium", "", "dailyChallenges", "Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "friends", "Lcom/cotozakadr/app/domain/model/Friend;", "globalLeaderboard", "Lcom/cotozakadr/app/domain/model/LeaderboardEntry;", "app_debug"})
public final class FakeContentDataSource {
    
    @javax.inject.Inject()
    public FakeContentDataSource() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.MovieFrameChallenge> dailyChallenges() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.Category> categories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.LeaderboardEntry> globalLeaderboard() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.Friend> friends() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.domain.model.UserProfile currentUser(boolean isPremium) {
        return null;
    }
}