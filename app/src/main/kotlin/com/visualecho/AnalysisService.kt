package com.visualecho.app.services

/**
 * Interface for native linguistic analysis.
 * Can be implemented using local ML models or external APIs.
 */
interface AnalysisService {
    suspend fun analyzeSpeech(targetText: String, audioData: ByteArray): AnalysisResult
}

data class AnalysisResult(
    val accuracy: Int,
    val feedback: String,
    val phonemeScores: List<PhonemeScore>
)

data class PhonemeScore(val symbol: String, val score: Int)