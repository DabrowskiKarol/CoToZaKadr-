package com.cotozakadr.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.cotozakadr.app.data.local.entity.GuessAttemptEntity

@Dao
interface GuessAttemptDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attempt: GuessAttemptEntity)

    @Query("SELECT COUNT(*) FROM guess_attempts WHERE challengeId = :challengeId")
    suspend fun countAttemptsForChallenge(challengeId: String): Int
}
