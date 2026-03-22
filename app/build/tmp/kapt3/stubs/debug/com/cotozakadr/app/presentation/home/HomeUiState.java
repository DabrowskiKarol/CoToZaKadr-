package com.cotozakadr.app.presentation.home;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.domain.model.Category;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import com.cotozakadr.app.domain.model.UserProfile;
import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010\u0016\u001a\u00020\nH\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2 = {"Lcom/cotozakadr/app/presentation/home/HomeUiState;", "", "dailyChallenge", "Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "categories", "", "Lcom/cotozakadr/app/domain/model/Category;", "profile", "Lcom/cotozakadr/app/domain/model/UserProfile;", "isPremium", "", "(Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;Ljava/util/List;Lcom/cotozakadr/app/domain/model/UserProfile;Z)V", "getCategories", "()Ljava/util/List;", "getDailyChallenge", "()Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "()Z", "getProfile", "()Lcom/cotozakadr/app/domain/model/UserProfile;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class HomeUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.cotozakadr.app.domain.model.MovieFrameChallenge dailyChallenge = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.cotozakadr.app.domain.model.Category> categories = null;
    @org.jetbrains.annotations.Nullable()
    private final com.cotozakadr.app.domain.model.UserProfile profile = null;
    private final boolean isPremium = false;
    
    public HomeUiState(@org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.MovieFrameChallenge dailyChallenge, @org.jetbrains.annotations.NotNull()
    java.util.List<com.cotozakadr.app.domain.model.Category> categories, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.UserProfile profile, boolean isPremium) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.MovieFrameChallenge getDailyChallenge() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.Category> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.UserProfile getProfile() {
        return null;
    }
    
    public final boolean isPremium() {
        return false;
    }
    
    public HomeUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.MovieFrameChallenge component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.Category> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.UserProfile component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.presentation.home.HomeUiState copy(@org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.MovieFrameChallenge dailyChallenge, @org.jetbrains.annotations.NotNull()
    java.util.List<com.cotozakadr.app.domain.model.Category> categories, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.UserProfile profile, boolean isPremium) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}