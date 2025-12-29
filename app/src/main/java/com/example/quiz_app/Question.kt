package com.example.quiz_app

data class Question(
    val question: String,
    val options: List<String>,
    val correctAnswer: String
)
