package com.cotozakadr.app.presentation.challenge;

import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.R;
import com.cotozakadr.app.domain.model.DailyChallengeResult;
import com.cotozakadr.app.domain.model.GuessAttempt;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.usecase.CalculateScoreUseCase;
import com.cotozakadr.app.domain.usecase.CheckGuessUseCase;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
import com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/cotozakadr/app/presentation/challenge/DailyChallengeViewModel;", "Landroidx/lifecycle/ViewModel;", "challengeRepository", "Lcom/cotozakadr/app/domain/repository/ChallengeRepository;", "refreshDailyChallengeUseCase", "Lcom/cotozakadr/app/domain/usecase/RefreshDailyChallengeUseCase;", "checkGuessUseCase", "Lcom/cotozakadr/app/domain/usecase/CheckGuessUseCase;", "calculateScoreUseCase", "Lcom/cotozakadr/app/domain/usecase/CalculateScoreUseCase;", "submitDailyChallengeResultUseCase", "Lcom/cotozakadr/app/domain/usecase/SubmitDailyChallengeResultUseCase;", "(Lcom/cotozakadr/app/domain/repository/ChallengeRepository;Lcom/cotozakadr/app/domain/usecase/RefreshDailyChallengeUseCase;Lcom/cotozakadr/app/domain/usecase/CheckGuessUseCase;Lcom/cotozakadr/app/domain/usecase/CalculateScoreUseCase;Lcom/cotozakadr/app/domain/usecase/SubmitDailyChallengeResultUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cotozakadr/app/presentation/challenge/DailyChallengeUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "dismissResult", "", "revealNextHint", "submitGuess", "updateGuess", "value", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DailyChallengeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.repository.ChallengeRepository challengeRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase refreshDailyChallengeUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.usecase.CheckGuessUseCase checkGuessUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.usecase.CalculateScoreUseCase calculateScoreUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase submitDailyChallengeResultUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.cotozakadr.app.presentation.challenge.DailyChallengeUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.challenge.DailyChallengeUiState> state = null;
    
    @javax.inject.Inject()
    public DailyChallengeViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.ChallengeRepository challengeRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase refreshDailyChallengeUseCase, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.usecase.CheckGuessUseCase checkGuessUseCase, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.usecase.CalculateScoreUseCase calculateScoreUseCase, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase submitDailyChallengeResultUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.challenge.DailyChallengeUiState> getState() {
        return null;
    }
    
    public final void updateGuess(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void revealNextHint() {
    }
    
    public final void submitGuess() {
    }
    
    public final void dismissResult() {
    }
}