package com.example.spamshield.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val message: String,

    val isSpam: Boolean,

    val confidence: Float,

    val timestamp: Long,

    val category: String,

    val reason: String,

    val sender: String,
)