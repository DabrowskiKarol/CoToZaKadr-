package com.cotozakadr.app.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.local.entity.ChallengeEntity;
import com.cotozakadr.app.data.local.entity.GuessAttemptEntity;
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/cotozakadr/app/data/local/CotoZaKadrDatabase;", "Landroidx/room/RoomDatabase;", "()V", "challengeDao", "Lcom/cotozakadr/app/data/local/dao/ChallengeDao;", "guessAttemptDao", "Lcom/cotozakadr/app/data/local/dao/GuessAttemptDao;", "playedChallengeDao", "Lcom/cotozakadr/app/data/local/dao/PlayedChallengeDao;", "app_debug"})
@androidx.room.Database(entities = {com.cotozakadr.app.data.local.entity.ChallengeEntity.class, com.cotozakadr.app.data.local.entity.PlayedChallengeEntity.class, com.cotozakadr.app.data.local.entity.GuessAttemptEntity.class}, version = 1, exportSchema = false)
public abstract class CotoZaKadrDatabase extends androidx.room.RoomDatabase {
    
    public CotoZaKadrDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.data.local.dao.ChallengeDao challengeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.data.local.dao.PlayedChallengeDao playedChallengeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.cotozakadr.app.data.local.dao.GuessAttemptDao guessAttemptDao();
}