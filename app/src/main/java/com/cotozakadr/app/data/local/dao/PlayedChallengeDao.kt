package com.cotozakadr.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayedChallengeDao {
    @Query("SELECT * FROM played_challenges ORDER BY playedAt DESC LIMIT 1")
    fun observeLatestResult(): Flow<PlayedChallengeEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(result: PlayedChallengeEntity)

    @Query("SELECT challengeId FROM played_challenges")
    suspend fun getPlayedChallengeIds(): List<String>
}
