package com.cotozakadr.app.presentation.home;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.domain.model.Category;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import com.cotozakadr.app.domain.model.UserProfile;
import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/cotozakadr/app/presentation/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "challengeRepository", "Lcom/cotozakadr/app/domain/repository/ChallengeRepository;", "categoryRepository", "Lcom/cotozakadr/app/domain/repository/CategoryRepository;", "authRepository", "Lcom/cotozakadr/app/domain/repository/AuthRepository;", "premiumRepository", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "refreshDailyChallengeUseCase", "Lcom/cotozakadr/app/domain/usecase/RefreshDailyChallengeUseCase;", "(Lcom/cotozakadr/app/domain/repository/ChallengeRepository;Lcom/cotozakadr/app/domain/repository/CategoryRepository;Lcom/cotozakadr/app/domain/repository/AuthRepository;Lcom/cotozakadr/app/domain/repository/PremiumRepository;Lcom/cotozakadr/app/domain/usecase/RefreshDailyChallengeUseCase;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cotozakadr/app/presentation/home/HomeUiState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase refreshDailyChallengeUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.home.HomeUiState> state = null;
    
    @javax.inject.Inject()
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.ChallengeRepository challengeRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.CategoryRepository categoryRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase refreshDailyChallengeUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.home.HomeUiState> getState() {
        return null;
    }
}