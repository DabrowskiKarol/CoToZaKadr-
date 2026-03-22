package com.cotozakadr.app.domain.repository;

import com.cotozakadr.app.core.model.AppLanguage;
import com.cotozakadr.app.core.model.ThemeMode;
import com.cotozakadr.app.domain.model.AppSettings;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/cotozakadr/app/domain/model/AppSettings;", "setOnboardingCompleted", "", "completed", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPremiumMockEnabled", "enabled", "updateLanguage", "language", "Lcom/cotozakadr/app/core/model/AppLanguage;", "(Lcom/cotozakadr/app/core/model/AppLanguage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateThemeMode", "themeMode", "Lcom/cotozakadr/app/core/model/ThemeMode;", "(Lcom/cotozakadr/app/core/model/ThemeMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface SettingsRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.AppSettings> observeSettings();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateLanguage(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateThemeMode(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.ThemeMode themeMode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object setOnboardingCompleted(boolean completed, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object setPremiumMockEnabled(boolean enabled, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}