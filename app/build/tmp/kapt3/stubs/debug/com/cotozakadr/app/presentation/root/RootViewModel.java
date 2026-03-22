package com.cotozakadr.app.presentation.root;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.core.localization.LocaleManager;
import com.cotozakadr.app.core.model.AppLanguage;
import com.cotozakadr.app.domain.model.AppSettings;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/cotozakadr/app/presentation/root/RootViewModel;", "Landroidx/lifecycle/ViewModel;", "settingsRepository", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "localeManager", "Lcom/cotozakadr/app/core/localization/LocaleManager;", "(Lcom/cotozakadr/app/domain/repository/SettingsRepository;Lcom/cotozakadr/app/core/localization/LocaleManager;)V", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cotozakadr/app/domain/model/AppSettings;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "syncLocale", "", "language", "Lcom/cotozakadr/app/core/model/AppLanguage;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RootViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.core.localization.LocaleManager localeManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.domain.model.AppSettings> settings = null;
    
    @javax.inject.Inject()
    public RootViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.localization.LocaleManager localeManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.domain.model.AppSettings> getSettings() {
        return null;
    }
    
    public final void syncLocale(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.AppLanguage language) {
    }
}