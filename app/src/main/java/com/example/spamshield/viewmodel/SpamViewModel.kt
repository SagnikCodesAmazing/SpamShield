package com.example.spamshield.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spamshield.database.AppDatabase
import com.example.spamshield.database.MessageEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SpamViewModel(
    private val database: AppDatabase
) : ViewModel() {

    private val _spamCount = MutableStateFlow(0)
    val spamCount: StateFlow<Int> = _spamCount

    private val _latestThreat =
        MutableStateFlow<MessageEntity?>(null)
    val messages =
        database.messageDao().getAllMessages()

    private val _threatLevel =
        MutableStateFlow("LOW")

    val threatLevel: StateFlow<String> =
        _threatLevel

    private val _latestTime =
        MutableStateFlow("No recent activity")

    val latestTime: StateFlow<String> =
        _latestTime
    val latestThreat: StateFlow<MessageEntity?> =
        _latestThreat

    init {
        loadData()
    }

    fun loadData() {

        viewModelScope.launch {

            val spam =
                database.messageDao().getSpamCount()

            val latest =
                database.messageDao().getLatestThreat()

            val latestTimestamp =
                database.messageDao().getLatestThreatTime()

            _spamCount.value = spam

            _latestThreat.value = latest

            _threatLevel.value =
                when {
                    spam > 20 -> "HIGH"
                    spam > 10 -> "MEDIUM"
                    spam > 0 -> "LOW"
                    else -> "SAFE"
                }
            _latestTime.value =
                latestTimestamp?.let {

                    val minutes =
                        ((System.currentTimeMillis() - it)
                                / 60000)

                    when {
                        minutes < 1 ->
                            "Just now"

                        minutes < 60 ->
                            "$minutes mins ago"

                        else ->
                            "${minutes / 60} hrs ago"
                    }

                } ?: "No activity"
        }
    }
}