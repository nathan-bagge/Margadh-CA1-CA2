//References:
//- Android Developers, Implement dark theme: https://developer.android.com/develop/ui/views/theming/darktheme
//- Android Developers, Save simple data with SharedPreferences: https://developer.android.com/training/data-storage/shared-preferences

package org.setu.margadh

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit

// Saves the user's light/dark choice and applies it across the whole app
object NightMode {

    private const val PREFS = "margadh_settings"
    private const val KEY_MODE = "night_mode"

    // Called on app start. Apply whatever was saved (follows the emulators settings if nothing is selected yet)
    fun apply(context: Context) {
        val mode = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getInt(KEY_MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    // Called by the toggle. Save the new choice and switch to it straight away
    fun set(context: Context, mode: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit { putInt(KEY_MODE, mode) }
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}