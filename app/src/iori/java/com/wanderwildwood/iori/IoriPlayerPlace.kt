package com.wanderwildwood.iori

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Where the audio widget is drawn: at the foot of home (as it comes), or under the date line.
 * The idea is inkOS 0.7's. At the top the home apps move down as they do for the home lines
 * ([IoriLinesPlace]), and stay there while nothing plays, so they do not move with the music.
 */
object IoriPlayerPlace {
    private const val KEY = "player_at_top"
    private var atTop by mutableStateOf<Boolean?>(null)

    fun top(context: Context): Boolean =
        atTop ?: Iori.prefs(context).getBoolean(KEY, false).also { atTop = it }

    fun set(context: Context, top: Boolean) {
        Iori.prefs(context).edit().putBoolean(KEY, top).apply()
        atTop = top
    }
}
