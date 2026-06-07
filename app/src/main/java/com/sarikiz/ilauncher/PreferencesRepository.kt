package com.sarikiz.ilauncher

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesRepository(private val context: Context) {
    private val FAVORITES_KEY = stringSetPreferencesKey("favorites")
    private val HIDDEN_KEY = stringSetPreferencesKey("hidden")
    private val ALIGNMENT_KEY = stringPreferencesKey("alignment") // "Left", "Center", "Right"
    private val THEME_KEY = stringPreferencesKey("theme") // "System", "Dark", "Light"
    private val LANGUAGE_KEY = stringPreferencesKey("language") // "en", "tr"

    val favoritesFlow: Flow<Set<String>> = context.dataStore.data.map { it[FAVORITES_KEY] ?: emptySet() }
    val hiddenFlow: Flow<Set<String>> = context.dataStore.data.map { it[HIDDEN_KEY] ?: emptySet() }
    val alignmentFlow: Flow<String> = context.dataStore.data.map { it[ALIGNMENT_KEY] ?: "Center" }
    val themeFlow: Flow<String> = context.dataStore.data.map { it[THEME_KEY] ?: "System" }
    val languageFlow: Flow<String> = context.dataStore.data.map { it[LANGUAGE_KEY] ?: "System" }

    suspend fun addFavorite(packageName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current + packageName
        }
    }

    suspend fun removeFavorite(packageName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current - packageName
        }
    }

    suspend fun hideApp(packageName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[HIDDEN_KEY] ?: emptySet()
            prefs[HIDDEN_KEY] = current + packageName
        }
    }

    suspend fun unhideApp(packageName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[HIDDEN_KEY] ?: emptySet()
            prefs[HIDDEN_KEY] = current - packageName
        }
    }

    suspend fun setAlignment(alignment: String) {
        context.dataStore.edit { it[ALIGNMENT_KEY] = alignment }
    }

    suspend fun setTheme(theme: String) {
        context.dataStore.edit { it[THEME_KEY] = theme }
    }

    suspend fun setLanguage(language: String) {
        context.dataStore.edit { it[LANGUAGE_KEY] = language }
    }
}
