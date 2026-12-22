package com.wanderwildwood.iori

import android.content.Context
import android.provider.Settings
import android.util.Log

/**
 * The front light, switched off and back on while automatic brightness is on.
 *
 * Automatic brightness works against a level written under it, so the light would not stay off.
 * Switching it off therefore pauses automatic and remembers that; switching it back on resumes
 * it. With manual brightness nothing here writes a setting.
 */
object IoriLight {
    private const val TAG = "IoriLight"
    private const val KEY_WAS_AUTOMATIC = "light_was_automatic"

    /** inkOS writes 1, not 0, for the light off. */
    private const val OFF = 1

    /** What to do about the mode: [automatic] is written when not null, [remember] always kept. */
    internal data class Step(val automatic: Boolean?, val remember: Boolean)

    internal fun goingOff(automatic: Boolean, level: Int, remembered: Boolean): Step = when {
        automatic -> Step(automatic = false, remember = true)
        // Already off: a slider writes "off" many times over, and must not forget the mode.
        level <= OFF -> Step(automatic = null, remember = remembered)
        else -> Step(automatic = null, remember = false)
    }

    /** Resumes automatic only if the light is still as it was left: off, in manual. */
    internal fun comingBack(automatic: Boolean, level: Int, remembered: Boolean): Step =
        Step(automatic = if (remembered && !automatic && level <= OFF) true else null, remember = false)

    /** Call before writing the light off. True when automatic brightness was paused for it. */
    fun goingOff(context: Context): Boolean = take(context, ::goingOff)

    /** Call before switching the light back on. True when automatic is on again and sets the level. */
    fun comingBack(context: Context): Boolean = take(context, ::comingBack)

    /** Call before writing a [level] picked on a slider. */
    fun beforeLevel(context: Context, level: Int) {
        if (level <= OFF) goingOff(context) else comingBack(context)
    }

    /** Whether the phone is setting the light by itself now. */
    fun isAutomatic(context: Context): Boolean = available(context) && Settings.System.getInt(
        context.contentResolver,
        Settings.System.SCREEN_BRIGHTNESS_MODE,
        Settings.System.SCREEN_BRIGHTNESS_MODE_MANUAL,
    ) == Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC

    // The system's own switch for the feature. Without it the mode setting has no effect, and a
    // light left to "automatic" would never come back.
    // Asked through the app's own resources: Resources.getSystem() leaves out what a phone's
    // overlay adds after the system has started.
    private fun available(context: Context): Boolean {
        val res = context.resources
        val id = res.getIdentifier("config_automatic_brightness_available", "bool", "android")
        return id == 0 || res.getBoolean(id)
    }

    /** Returns whether the mode was changed. */
    private fun take(context: Context, decide: (Boolean, Int, Boolean) -> Step): Boolean = try {
        val resolver = context.contentResolver
        val prefs = Iori.prefs(context)
        val remembered = prefs.getBoolean(KEY_WAS_AUTOMATIC, false)
        val level = Settings.System.getInt(resolver, Settings.System.SCREEN_BRIGHTNESS)
        val step = decide(isAutomatic(context), level, remembered)
        val changed = step.automatic != null && Settings.System.putInt(
            resolver,
            Settings.System.SCREEN_BRIGHTNESS_MODE,
            if (step.automatic) Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC
            else Settings.System.SCREEN_BRIGHTNESS_MODE_MANUAL,
        )
        if (step.remember != remembered) {
            prefs.edit().putBoolean(KEY_WAS_AUTOMATIC, step.remember).apply()
        }
        changed
    } catch (e: Exception) {
        Log.w(TAG, "could not change the brightness mode", e)
        false
    }
}
