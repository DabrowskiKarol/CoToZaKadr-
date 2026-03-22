package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.model.Friend;
import com.cotozakadr.app.domain.repository.FriendsRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011H\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0012"}, d2 = {"Lcom/cotozakadr/app/data/repository/FriendsRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/FriendsRepository;", "fakeContentDataSource", "Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "(Lcom/cotozakadr/app/data/remote/FakeContentDataSource;)V", "friends", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/cotozakadr/app/domain/model/Friend;", "addFriend", "Lkotlin/Result;", "", "username", "", "addFriend-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeFriends", "Lkotlinx/coroutines/flow/Flow;", "app_debug"})
public final class FriendsRepositoryImpl implements com.cotozakadr.app.domain.repository.FriendsRepository {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.cotozakadr.app.domain.model.Friend>> friends = null;
    
    @javax.inject.Inject()
    public FriendsRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.cotozakadr.app.domain.model.Friend>> observeFriends() {
        return null;
    }
}