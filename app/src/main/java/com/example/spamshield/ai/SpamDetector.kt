package com.example.spamshield.ai

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import android.content.Context
import android.util.Log

class SpamDetector(
    private val context: Context
) {

    private val env = OrtEnvironment.getEnvironment()

    private val session: OrtSession

    init {

        val modelBytes =
            context.assets.open("spam_classifier.onnx")
                .readBytes()

        session =
            env.createSession(modelBytes)
    }

    fun predict(
        embedding: FloatArray
    ): PredictionResult{

        val inputTensor =
            OnnxTensor.createTensor(
                env,
                arrayOf(embedding)
            )

        val outputs =
            session.run(
                mapOf(
                    "float_input" to inputTensor
                )
            )
        val labelTensor =
            outputs[0].value as LongArray

        val label =
            labelTensor[0]

        val probabilitySequence =
            outputs[1].value as List<*>

        val onnxMap =
            probabilitySequence[0] as ai.onnxruntime.OnnxMap

        val probabilities =
            onnxMap.getValue() as Map<Long, Float>

        val spamProbability =
            probabilities[1L] ?: 0f

        return PredictionResult(
            isSpam = spamProbability > 0.5f,
            confidence = spamProbability * 100f
        )

    }
    data class PredictionResult(
        val isSpam: Boolean,
        val confidence: Float
    )
}