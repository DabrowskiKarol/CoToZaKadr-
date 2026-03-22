package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\r"}, d2 = {"Lcom/cotozakadr/app/data/repository/PremiumRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "settingsRepository", "Lcom/cotozakadr/app/domain/repository/SettingsRepository;", "(Lcom/cotozakadr/app/domain/repository/SettingsRepository;)V", "observePremiumStatus", "Lkotlinx/coroutines/flow/Flow;", "", "restorePurchases", "Lkotlin/Result;", "", "restorePurchases-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class PremiumRepositoryImpl implements com.cotozakadr.app.domain.repository.PremiumRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository = null;
    
    @javax.inject.Inject()
    public PremiumRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.SettingsRepository settingsRepository) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> observePremiumStatus() {
        return null;
    }
}