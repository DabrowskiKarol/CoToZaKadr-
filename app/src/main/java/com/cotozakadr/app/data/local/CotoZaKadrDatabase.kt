package com.cotozakadr.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.cotozakadr.app.data.local.dao.ChallengeDao
import com.cotozakadr.app.data.local.dao.GuessAttemptDao
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao
import com.cotozakadr.app.data.local.entity.ChallengeEntity
import com.cotozakadr.app.data.local.entity.GuessAttemptEntity
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity

@Database(
    entities = [ChallengeEntity::class, PlayedChallengeEntity::class, GuessAttemptEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class CotoZaKadrDatabase : RoomDatabase() {
    abstract fun challengeDao(): ChallengeDao
    abstract fun playedChallengeDao(): PlayedChallengeDao
    abstract fun guessAttemptDao(): GuessAttemptDao
}
