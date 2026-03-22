package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.local.prefs.SettingsDataStore;
import com.cotozakadr.app.domain.model.AppSettings;
import com.cotozakadr.app.core.model.AppLanguage;
import com.cotozakadr.app.core.model.ThemeMode;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/cotozakadr/app/data/repository/SettingsRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "settingsDataStore", "Lcom/cotozakadr/app/data/local/prefs/SettingsDataStore;", "(Lcom/cotozakadr/app/data/local/prefs/SettingsDataStore;)V", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/cotozakadr/app/domain/model/AppSettings;", "setOnboardingCompleted", "", "completed", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPremiumMockEnabled", "enabled", "updateLanguage", "language", "Lcom/cotozakadr/app/core/model/AppLanguage;", "(Lcom/cotozakadr/app/core/model/AppLanguage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateThemeMode", "themeMode", "Lcom/cotozakadr/app/core/model/ThemeMode;", "(Lcom/cotozakadr/app/core/model/ThemeMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class SettingsRepositoryImpl implements com.cotozakadr.app.domain.repository.SettingsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.local.prefs.SettingsDataStore settingsDataStore = null;
    
    @javax.inject.Inject()
    public SettingsRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.prefs.SettingsDataStore settingsDataStore) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.AppSettings> observeSettings() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateLanguage(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateThemeMode(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.ThemeMode themeMode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object setOnboardingCompleted(boolean completed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object setPremiumMockEnabled(boolean enabled, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}