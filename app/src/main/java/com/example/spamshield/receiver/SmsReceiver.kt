package com.example.spamshield.receiver

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsMessage
import android.util.Log
import androidx.core.app.ActivityCompat
import com.example.spamshield.ai.AIManager
import com.example.spamshield.ai.AIManager.detector
import com.example.spamshield.ai.MiniLMEmbedder
import com.example.spamshield.ai.SpamDetector
import com.example.spamshield.api.RetrofitInstance
import com.example.spamshield.api.SpamRequest
import com.example.spamshield.database.AppDatabase
import com.example.spamshield.database.MessageEntity
import com.example.spamshield.utils.NotificationHelper
import com.example.spamshield.utils.ProtectionManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {

    override fun onReceive(

        context: Context,
        intent: Intent
    ) {
        if (
            !ProtectionManager.isProtectionEnabled(context)
        ) {
            return
        }
        val bundle: Bundle? = intent.extras

        try {

            if (bundle != null) {

                val pdus = bundle["pdus"] as Array<*>

                for (pdu in pdus) {

                    val format = bundle.getString("format")

                    val sms = SmsMessage.createFromPdu(
                        pdu as ByteArray,
                        format
                    )

                    val message = sms.messageBody
                    val sender =
                        sms.originatingAddress ?: "Unknown"
                    AIManager.init(context)

                    val embedding =
                        AIManager.embedder.embed(message)

                    val score =
                        AIManager.detector.predict(embedding)

                    val result = detector.predict(embedding)

                    val isSpam = result.isSpam
                    val confidence = result.confidence

                    Log.d(
                        "SMS_RECEIVED",
                        message
                    )

                    val lowerMessage = message.lowercase()

                    val category =
                        when {

                            "bank" in lowerMessage ||
                                    "account" in lowerMessage ->
                                "Banking Scam"

                            "otp" in lowerMessage ->
                                "OTP Fraud"

                            "offer" in lowerMessage ||
                                    "win" in lowerMessage ->
                                "Promotional Spam"

                            "urgent" in lowerMessage ->
                                "Urgency Scam"

                            else ->
                                "Suspicious Message"
                        }

                    val reason =
                        when {

                            "http" in lowerMessage ->
                                "Contains suspicious link"

                            "urgent" in lowerMessage ->
                                "Uses urgency-based language"

                            "win" in lowerMessage ->
                                "Claims unrealistic rewards"

                            "bank" in lowerMessage ->
                                "Targets banking information"

                            else ->
                                "Detected unusual spam pattern"
                        }

                    val pendingResult = goAsync()

                    CoroutineScope(Dispatchers.IO).launch {

                        try {

                            if (isSpam) {

                                if (ActivityCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.POST_NOTIFICATIONS
                                    ) != PackageManager.PERMISSION_GRANTED
                                ) {
                                    return@launch
                                }
                                NotificationHelper.showNotification(
                                    context,
                                    "⚠ Spam Alert",
                                    message
                                )

                                val database =
                                    AppDatabase.getDatabase(context)

                                database.messageDao().insertMessage(

                                    MessageEntity(
                                        message = message,
                                        isSpam = isSpam,
                                        confidence = confidence,
                                        timestamp = System.currentTimeMillis(),
                                        category = category,
                                        reason = reason,
                                        sender = sender
                                    )
                                )
                                Log.d("SMS_BODY", message)
                                Log.d("SPAM_SCORE", score.toString())
                                Log.d("IS_SPAM", isSpam.toString())
                                Log.d(
                                    "DB_INSERT",
                                    "Spam saved successfully"
                                )
                            }

                        } catch (e: Exception) {

                            Log.e(
                                "LOCAL_AI_ERROR",
                                e.toString()
                            )

                        } finally {

                            pendingResult.finish()
                        }
                    }
                }
            }

        } catch (e: Exception) {

            Log.e(
                "SmsReceiver",
                e.toString()
            )
        }
    }
}