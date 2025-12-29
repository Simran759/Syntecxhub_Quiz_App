package com.example.quiz_app

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


 class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var optionsGroup: RadioGroup
    private lateinit var nextBtn: Button
    private lateinit var timerText: TextView

    private var currentIndex = 0
    private var score = 0
    private var timer: CountDownTimer? = null

    private val questions = mutableListOf(
        Question(
            "Which language is recommended for Android?",
            listOf("Java", "Kotlin", "Python", "Swift"),
            "Kotlin"
        ),
        Question(
            "What does APK stand for?",
            listOf("Android Package Kit", "Application Package", "Android Program"),
            "Android Package Kit"
        ),
        Question(
            "Which file defines UI layout?",
            listOf("Kotlin file", "XML file", "Manifest"),
            "XML file"
        )
    ).shuffled()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        optionsGroup = findViewById(R.id.optionsGroup)
        nextBtn = findViewById(R.id.nextBtn)
        timerText = findViewById(R.id.timerText)

        loadQuestion()

        nextBtn.setOnClickListener {
            checkAnswer()
        }
    }

    // Loads question + options
    private fun loadQuestion() {
        if (currentIndex >= questions.size) {
            showResult()
            return
        }

        startTimer()

        val q = questions[currentIndex]
        questionText.text = q.question
        optionsGroup.removeAllViews()

        val shuffledOptions = q.options.shuffled()
        for (option in shuffledOptions) {
            val rb = RadioButton(this)
            rb.text = option
            optionsGroup.addView(rb)
        }

        questionText.startAnimation(
            AnimationUtils.loadAnimation(this, R.anim.fade_in)
        )
    }

    // Checks selected answer
    private fun checkAnswer() {
        timer?.cancel()

        val selectedId = optionsGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Select an option", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedText =
            findViewById<RadioButton>(selectedId).text.toString()

        if (selectedText == questions[currentIndex].correctAnswer) {
            score++
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(
                this,
                "Wrong! Correct: ${questions[currentIndex].correctAnswer}",
                Toast.LENGTH_SHORT
            ).show()
        }

        currentIndex++
        loadQuestion()
    }

    // Timer per question
    private fun startTimer() {
        timer?.cancel()
        timer = object : CountDownTimer(15000, 1000) {
            override fun onTick(ms: Long) {
                timerText.text = "Time: ${ms / 1000}"
            }

            override fun onFinish() {
                Toast.makeText(this@QuizActivity, "Time Up!", Toast.LENGTH_SHORT).show()
                currentIndex++
                loadQuestion()
            }
        }.start()
    }

    // Move to result screen
    private fun showResult() {
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("total", questions.size)
        startActivity(intent)
        finish()
    }

 }
