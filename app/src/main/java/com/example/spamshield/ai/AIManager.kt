package com.example.spamshield.ai

import android.content.Context

object AIManager {

    private var initialized = false

    lateinit var embedder: MiniLMEmbedder
        private set

    lateinit var detector: SpamDetector
        private set

    fun init(context: Context) {

        if (initialized) return

        embedder = MiniLMEmbedder(context)
        detector = SpamDetector(context)

        initialized = true
    }
}