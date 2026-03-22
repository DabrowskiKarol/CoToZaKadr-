package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.model.UserProfile;
import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0010"}, d2 = {"Lcom/cotozakadr/app/data/repository/MockAuthRepository;", "Lcom/cotozakadr/app/domain/repository/AuthRepository;", "fakeContentDataSource", "Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "premiumRepository", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "(Lcom/cotozakadr/app/data/remote/FakeContentDataSource;Lcom/cotozakadr/app/domain/repository/PremiumRepository;)V", "observeUserProfile", "Lkotlinx/coroutines/flow/Flow;", "Lcom/cotozakadr/app/domain/model/UserProfile;", "signInWithGoogle", "Lkotlin/Result;", "", "signInWithGoogle-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signOut", "app_debug"})
public final class MockAuthRepository implements com.cotozakadr.app.domain.repository.AuthRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository = null;
    
    @javax.inject.Inject()
    public MockAuthRepository(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.UserProfile> observeUserProfile() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object signOut(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}