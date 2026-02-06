package com.visualecho.app.models

data class User(val id: String, val username: String)

data class ProgressStats(
    val streak: Int,
    val totalMinutes: Int,
    val activeDays: Int
)

enum class LearningMode { BEGINNER, ADVANCED }

data class PhonemeFeedback(
    val symbol: String,
    val score: Int,
    val timestamp: Long
)