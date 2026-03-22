package com.cotozakadr.app.presentation.profile;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.core.model.AppLanguage;
import com.cotozakadr.app.core.model.ThemeMode;
import com.cotozakadr.app.domain.model.AppSettings;
import com.cotozakadr.app.domain.model.UserProfile;
import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/cotozakadr/app/presentation/profile/ProfileUiState;", "", "profile", "Lcom/cotozakadr/app/domain/model/UserProfile;", "settings", "Lcom/cotozakadr/app/domain/model/AppSettings;", "isPremium", "", "(Lcom/cotozakadr/app/domain/model/UserProfile;Lcom/cotozakadr/app/domain/model/AppSettings;Z)V", "()Z", "getProfile", "()Lcom/cotozakadr/app/domain/model/UserProfile;", "getSettings", "()Lcom/cotozakadr/app/domain/model/AppSettings;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class ProfileUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.cotozakadr.app.domain.model.UserProfile profile = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.model.AppSettings settings = null;
    private final boolean isPremium = false;
    
    public ProfileUiState(@org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.UserProfile profile, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.AppSettings settings, boolean isPremium) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.UserProfile getProfile() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.domain.model.AppSettings getSettings() {
        return null;
    }
    
    public final boolean isPremium() {
        return false;
    }
    
    public ProfileUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.UserProfile component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.domain.model.AppSettings component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.presentation.profile.ProfileUiState copy(@org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.UserProfile profile, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.AppSettings settings, boolean isPremium) {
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