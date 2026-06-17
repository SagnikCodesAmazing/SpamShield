package com.example.spamshield.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {

    @Insert
    suspend fun insertMessage(message: MessageEntity)

    @Query("SELECT * FROM messages ORDER BY timestamp DESC")
    fun getAllMessages(): Flow<List<MessageEntity>>

    @Query("SELECT COUNT(*) FROM messages WHERE isSpam = 1")
    suspend fun getSpamCount(): Int

    @Query(
        "SELECT * FROM messages WHERE isSpam = 1 ORDER BY timestamp DESC LIMIT 1"
    )
    suspend fun getLatestThreat(): MessageEntity?

    @Query(
        "SELECT timestamp FROM messages WHERE isSpam = 1 ORDER BY timestamp DESC LIMIT 1"
    )
    suspend fun getLatestThreatTime(): Long?
}