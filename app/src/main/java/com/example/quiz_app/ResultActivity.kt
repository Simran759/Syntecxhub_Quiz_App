package com.example.quiz_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.quiz_app.data.HighScoreEntity
import com.example.quiz_app.data.QuizDatabase
import kotlinx.coroutines.launch

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val highScoreText = findViewById<TextView>(R.id.highScoreText)
        val homeBtn = findViewById<Button>(R.id.homeBtn)

        scoreText.text = "Score: $score / $total"

        val dao = QuizDatabase.getDatabase(this).highScoreDao()

        lifecycleScope.launch {
            val high = dao.getHighScore() ?: 0
            if (score > high) {
                dao.saveHighScore(HighScoreEntity(score = score))
                highScoreText.text = "High Score: $score"
            } else {
                highScoreText.text = "High Score: $high"
            }
        }

        homeBtn.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}
