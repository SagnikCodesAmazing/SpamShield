package com.example.spamshield.utils

import android.content.Context

object ProtectionManager {

    private const val PREF_NAME = "spamshield_prefs"
    private const val KEY_PROTECTION = "protection_enabled"

    fun isProtectionEnabled(context: Context): Boolean {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        return prefs.getBoolean(KEY_PROTECTION, true)
    }

    fun setProtectionEnabled(
        context: Context,
        enabled: Boolean
    ) {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit()
            .putBoolean(KEY_PROTECTION, enabled)
            .apply()
    }
}