package com.cotozakadr.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\'\u00a8\u0006\r"}, d2 = {"Lcom/cotozakadr/app/data/local/dao/PlayedChallengeDao;", "", "getPlayedChallengeIds", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "result", "Lcom/cotozakadr/app/data/local/entity/PlayedChallengeEntity;", "(Lcom/cotozakadr/app/data/local/entity/PlayedChallengeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeLatestResult", "Lkotlinx/coroutines/flow/Flow;", "app_debug"})
@androidx.room.Dao()
public abstract interface PlayedChallengeDao {
    
    @androidx.room.Query(value = "SELECT * FROM played_challenges ORDER BY playedAt DESC LIMIT 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.cotozakadr.app.data.local.entity.PlayedChallengeEntity> observeLatestResult();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.data.local.entity.PlayedChallengeEntity result, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT challengeId FROM played_challenges")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPlayedChallengeIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
}