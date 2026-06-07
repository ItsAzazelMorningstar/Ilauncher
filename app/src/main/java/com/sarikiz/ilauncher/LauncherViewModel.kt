package com.sarikiz.ilauncher

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LauncherViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = PreferencesRepository(application)

    val favorites: StateFlow<Set<String>> = repository.favoritesFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, emptySet())

    val hiddenApps: StateFlow<Set<String>> = repository.hiddenFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, emptySet())

    val alignment: StateFlow<String> = repository.alignmentFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, "Center")

    val theme: StateFlow<String> = repository.themeFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, "System")

    val language: StateFlow<String> = repository.languageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, "System")

    fun addFavorite(packageName: String) = viewModelScope.launch {
        repository.addFavorite(packageName)
    }

    fun removeFavorite(packageName: String) = viewModelScope.launch {
        repository.removeFavorite(packageName)
    }

    fun hideApp(packageName: String) = viewModelScope.launch {
        repository.hideApp(packageName)
    }

    fun unhideApp(packageName: String) = viewModelScope.launch {
        repository.unhideApp(packageName)
    }

    fun setAlignment(align: String) = viewModelScope.launch {
        repository.setAlignment(align)
    }

    fun setTheme(theme: String) = viewModelScope.launch {
        repository.setTheme(theme)
    }

    fun setLanguage(lang: String) = viewModelScope.launch {
        repository.setLanguage(lang)
    }
}
