package com.example.spamshield.ai

import android.content.Context

class TokenizerHelper(
    context: Context
) {

    fun encode(text: String): EncodingResult {

        return EncodingResult(
            inputIds = longArrayOf(
                101,
                2489,
                2769,
                2085,
                102
            ),
            attentionMask = longArrayOf(
                1, 1, 1, 1, 1
            ),
            tokenTypeIds = longArrayOf(
                0, 0, 0, 0, 0
            )
        )
    }
}

data class EncodingResult(
    val inputIds: LongArray,
    val attentionMask: LongArray,
    val tokenTypeIds: LongArray
)