package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.model.DailyChallengeResult;
import com.cotozakadr.app.domain.model.GuessAttempt;
import com.cotozakadr.app.domain.model.MovieFrameChallenge;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014H\u0016J\u0010\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0016J\u000e\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/cotozakadr/app/data/repository/ChallengeRepositoryImpl;", "Lcom/cotozakadr/app/domain/repository/ChallengeRepository;", "fakeContentDataSource", "Lcom/cotozakadr/app/data/remote/FakeContentDataSource;", "challengeDao", "Lcom/cotozakadr/app/data/local/dao/ChallengeDao;", "playedChallengeDao", "Lcom/cotozakadr/app/data/local/dao/PlayedChallengeDao;", "guessAttemptDao", "Lcom/cotozakadr/app/data/local/dao/GuessAttemptDao;", "(Lcom/cotozakadr/app/data/remote/FakeContentDataSource;Lcom/cotozakadr/app/data/local/dao/ChallengeDao;Lcom/cotozakadr/app/data/local/dao/PlayedChallengeDao;Lcom/cotozakadr/app/data/local/dao/GuessAttemptDao;)V", "getChallengeById", "Lcom/cotozakadr/app/domain/model/MovieFrameChallenge;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayedChallengeIds", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeDailyChallenge", "Lkotlinx/coroutines/flow/Flow;", "observeLatestResult", "Lcom/cotozakadr/app/domain/model/DailyChallengeResult;", "refreshDailyChallenge", "", "saveGuessAttempt", "attempt", "Lcom/cotozakadr/app/domain/model/GuessAttempt;", "(Lcom/cotozakadr/app/domain/model/GuessAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitDailyResult", "result", "(Lcom/cotozakadr/app/domain/model/DailyChallengeResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ChallengeRepositoryImpl implements com.cotozakadr.app.domain.repository.ChallengeRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.local.dao.ChallengeDao challengeDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.local.dao.PlayedChallengeDao playedChallengeDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.cotozakadr.app.data.local.dao.GuessAttemptDao guessAttemptDao = null;
    
    @javax.inject.Inject()
    public ChallengeRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.remote.FakeContentDataSource fakeContentDataSource, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.dao.ChallengeDao challengeDao, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.dao.PlayedChallengeDao playedChallengeDao, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.dao.GuessAttemptDao guessAttemptDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.MovieFrameChallenge> observeDailyChallenge() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refreshDailyChallenge(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getChallengeById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.cotozakadr.app.domain.model.MovieFrameChallenge> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object submitDailyResult(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.DailyChallengeResult result, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.cotozakadr.app.domain.model.DailyChallengeResult> observeLatestResult() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getPlayedChallengeIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object saveGuessAttempt(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.model.GuessAttempt attempt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}