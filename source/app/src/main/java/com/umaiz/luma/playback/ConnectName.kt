package com.umaiz.luma.playback

import android.content.Context

/**
 * What this phone is called in Spotify's device list: the phone's own name,
 * as its owner set it in the system, and the app's after it, so two phones
 * running Luma are told apart ("OnePlus 8T (Luma)" and "Phone (3a) (Luma)")
 * rather than both reading "Luma".
 */
object ConnectName {
    fun of(context: Context): String {
        val phone = runCatching {
            android.provider.Settings.Global.getString(context.contentResolver, "device_name")
        }.getOrNull()?.trim()?.takeIf { it.isNotEmpty() }
            ?: listOfNotNull(android.os.Build.MANUFACTURER?.replaceFirstChar { it.uppercase() }, android.os.Build.MODEL)
                .joinToString(" ").trim().ifEmpty { "Android" }
        return "$phone (Luma)"
    }
}
