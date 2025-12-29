package com.example.quiz_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface HighScoreDao {

    @Query("SELECT score FROM high_score WHERE id = 1")
    suspend fun getHighScore(): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveHighScore(highScore: HighScoreEntity)
}
