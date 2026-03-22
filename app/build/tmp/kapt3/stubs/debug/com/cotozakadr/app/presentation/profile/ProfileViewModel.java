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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001a"}, d2 = {"Lcom/cotozakadr/app/presentation/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/cotozakadr/app/domain/repository/AuthRepository;", "settingsRepository", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "premiumRepository", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "(Lcom/cotozakadr/app/domain/repository/AuthRepository;Lcom/cotozakadr/app/domain/repository/SettingsRepository;Lcom/cotozakadr/app/domain/repository/PremiumRepository;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cotozakadr/app/presentation/profile/ProfileUiState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "logout", "", "restorePurchases", "togglePremium", "enabled", "", "updateLanguage", "language", "Lcom/cotozakadr/app/core/model/AppLanguage;", "updateTheme", "themeMode", "Lcom/cotozakadr/app/core/model/ThemeMode;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.profile.ProfileUiState> state = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.profile.ProfileUiState> getState() {
        return null;
    }
    
    public final void updateLanguage(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.AppLanguage language) {
    }
    
    public final void updateTheme(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.ThemeMode themeMode) {
    }
    
    public final void togglePremium(boolean enabled) {
    }
    
    public final void restorePurchases() {
    }
    
    public final void logout() {
    }
}