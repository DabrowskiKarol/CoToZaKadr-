package com.cotozakadr.app.core.localization;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import com.cotozakadr.app.core.model.AppLanguage;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/cotozakadr/app/core/localization/LocaleManager;", "", "settingsRepository", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "(Lcom/cotozakadr/app/domain/repository/SettingsRepository;)V", "applyLanguage", "", "language", "Lcom/cotozakadr/app/core/model/AppLanguage;", "applyStoredLanguage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class LocaleManager {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository = null;
    
    @javax.inject.Inject()
    public LocaleManager(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object applyStoredLanguage(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void applyLanguage(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.core.model.AppLanguage language) {
    }
}