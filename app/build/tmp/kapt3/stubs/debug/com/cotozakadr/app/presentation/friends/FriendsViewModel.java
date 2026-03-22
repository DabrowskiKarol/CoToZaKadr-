package com.cotozakadr.app.presentation.friends;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.R;
import com.cotozakadr.app.domain.model.Friend;
import com.cotozakadr.app.domain.repository.FriendsRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0011"}, d2 = {"Lcom/cotozakadr/app/presentation/friends/FriendsViewModel;", "Landroidx/lifecycle/ViewModel;", "friendsRepository", "Lcom/cotozakadr/app/domain/repository/FriendsRepository;", "(Lcom/cotozakadr/app/domain/repository/FriendsRepository;)V", "internalState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cotozakadr/app/presentation/friends/FriendsUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "addFriend", "", "updateUsername", "username", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FriendsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.FriendsRepository friendsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.cotozakadr.app.presentation.friends.FriendsUiState> internalState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.friends.FriendsUiState> state = null;
    
    @javax.inject.Inject()
    public FriendsViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.FriendsRepository friendsRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.friends.FriendsUiState> getState() {
        return null;
    }
    
    public final void updateUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
    }
    
    public final void addFriend() {
    }
}