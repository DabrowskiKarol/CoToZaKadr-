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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\t\u0010&\u001a\u00020\fH\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJt\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u00020\fH\u00d6\u0001J\t\u00100\u001a\u00020\u0007H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001c\u00a8\u00061"}, d2 = {"Lcom/cotozakadr/app/presentation/challenge/DailyChallengeUiState;", "", "isLoading", "", "challenge", "Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "guessInput", "", "attempts", "", "Lcom/cotozakadr/app/domain/model/GuessAttempt;", "revealedHintCount", "", "isCompleted", "result", "Lcom/cotozakadr/app/domain/model/DailyChallengeResult;", "showResultDialog", "inputErrorRes", "(ZLcom/cotozakadr/app/domain/model/MovieFrameChallenge;Ljava/lang/String;Ljava/util/List;IZLcom/cotozakadr/app/domain/model/DailyChallengeResult;ZLjava/lang/Integer;)V", "getAttempts", "()Ljava/util/List;", "getChallenge", "()Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "getGuessInput", "()Ljava/lang/String;", "getInputErrorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getResult", "()Lcom/cotozakadr/app/domain/model/DailyChallengeResult;", "getRevealedHintCount", "()I", "getShowResultDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLcom/cotozakadr/app/domain/model/MovieFrameChallenge;Ljava/lang/String;Ljava/util/List;IZLcom/cotozakadr/app/domain/model/DailyChallengeResult;ZLjava/lang/Integer;)Lcom/cotozakadr/app/presentation/challenge/DailyChallengeUiState;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class DailyChallengeUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final com.cotozakadr.app.domain.model.MovieFrameChallenge challenge = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String guessInput = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.cotozakadr.app.domain.model.GuessAttempt> attempts = null;
    private final int revealedHintCount = 0;
    private final boolean isCompleted = false;
    @org.jetbrains.annotations.Nullable()
    private final com.cotozakadr.app.domain.model.DailyChallengeResult result = null;
    private final boolean showResultDialog = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer inputErrorRes = null;
    
    public DailyChallengeUiState(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.MovieFrameChallenge challenge, @org.jetbrains.annotations.NotNull()
    java.lang.String guessInput, @org.jetbrains.annotations.NotNull()
    java.util.List<com.cotozakadr.app.domain.model.GuessAttempt> attempts, int revealedHintCount, boolean isCompleted, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.DailyChallengeResult result, boolean showResultDialog, @org.jetbrains.annotations.Nullable()
    java.lang.Integer inputErrorRes) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.MovieFrameChallenge getChallenge() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getGuessInput() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.GuessAttempt> getAttempts() {
        return null;
    }
    
    public final int getRevealedHintCount() {
        return 0;
    }
    
    public final boolean isCompleted() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.DailyChallengeResult getResult() {
        return null;
    }
    
    public final boolean getShowResultDialog() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getInputErrorRes() {
        return null;
    }
    
    public DailyChallengeUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.MovieFrameChallenge component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.cotozakadr.app.domain.model.GuessAttempt> component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.cotozakadr.app.domain.model.DailyChallengeResult component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.cotozakadr.app.presentation.challenge.DailyChallengeUiState copy(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.MovieFrameChallenge challenge, @org.jetbrains.annotations.NotNull()
    java.lang.String guessInput, @org.jetbrains.annotations.NotNull()
    java.util.List<com.cotozakadr.app.domain.model.GuessAttempt> attempts, int revealedHintCount, boolean isCompleted, @org.jetbrains.annotations.Nullable()
    com.cotozakadr.app.domain.model.DailyChallengeResult result, boolean showResultDialog, @org.jetbrains.annotations.Nullable()
    java.lang.Integer inputErrorRes) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}