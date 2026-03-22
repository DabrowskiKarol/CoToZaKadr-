package com.cotozakadr.app.domain.repository;

import com.cotozakadr.app.domain.model.DailyChallengeResult;
import com.cotozakadr.app.domain.model.GuessAttempt;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000bH&J\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH&J\u000e\u0010\u000e\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/cotozakadr/app/domain/repository/ChallengeRepository;", "", "getChallengeById", "Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayedChallengeIds", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeDailyChallenge", "Lkotlinx/coroutines/flow/Flow;", "observeLatestResult", "Lcom/cotozakadr/app/domain/model/DailyChallengeResult;", "refreshDailyChallenge", "", "saveGuessAttempt", "attempt", "Lcom/cotozakadr/app/domain/model/GuessAttempt;", "(Lcom/cotozakadr/app/domain/model/GuessAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitDailyResult", "result", "(Lcom/cotozakadr/app/domain/model/DailyChallengeResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ChallengeRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.MovieFrameChallenge> observeDailyChallenge();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshDailyChallenge(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getChallengeById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.cotozakadr.app.domain.model.MovieFrameChallenge> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitDailyResult(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.DailyChallengeResult result, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.DailyChallengeResult> observeLatestResult();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPlayedChallengeIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object saveGuessAttempt(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.GuessAttempt attempt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}