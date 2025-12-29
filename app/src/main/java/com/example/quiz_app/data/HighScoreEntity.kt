package com.example.quiz_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "high_score")
data class HighScoreEntity(
    @PrimaryKey val id: Int = 1, // single row only
    val score: Int
)
