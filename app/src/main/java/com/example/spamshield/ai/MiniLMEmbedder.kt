package com.example.spamshield.ai

import ai.onnxruntime.OnnxTensor
import android.content.Context
import android.util.Log
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import java.nio.LongBuffer
class MiniLMEmbedder(
    private val context: Context
) {

    private val env = OrtEnvironment.getEnvironment()

    private val session: OrtSession

    private val tokenizer: TokenizerHelper =
        TokenizerHelper(context)

    init {

        val modelBytes =
            context.assets
                .open("model.onnx")
                .readBytes()

        session =
            env.createSession(modelBytes)

        Log.d(
            "MINILM",
            "Model loaded successfully"
        )
    }

    fun embed(text: String): FloatArray {

        val encoding = tokenizer.encode(text)

        val shape = longArrayOf(
            1,
            encoding.inputIds.size.toLong()
        )

        val inputIds =
            OnnxTensor.createTensor(
                env,
                LongBuffer.wrap(encoding.inputIds),
                shape
            )

        val attentionMask =
            OnnxTensor.createTensor(
                env,
                LongBuffer.wrap(encoding.attentionMask),
                shape
            )

        val tokenTypeIds =
            OnnxTensor.createTensor(
                env,
                LongBuffer.wrap(encoding.tokenTypeIds),
                shape
            )

        val outputs =
            session.run(
                mapOf(
                    "input_ids" to inputIds,
                    "attention_mask" to attentionMask,
                    "token_type_ids" to tokenTypeIds
                )
            )

        val result =
            outputs[0].value as Array<Array<FloatArray>>

        return result[0][0]
    }
}