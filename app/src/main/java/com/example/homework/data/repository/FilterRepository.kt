package com.example.homework.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.homework.data.models.FilterSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "filter_settings")

class FilterRepository(private val context: Context) {
    
    companion object {
        val SORT_BY = stringPreferencesKey("sort_by")
        val ORDER = stringPreferencesKey("order")
        val LANGUAGE = stringPreferencesKey("language")
    }

    val filterSettingsFlow: Flow<FilterSettings> = context.dataStore.data.map { preferences ->
        FilterSettings(
            sortBy = preferences[SORT_BY] ?: "stars",
            order = preferences[ORDER] ?: "desc",
            language = preferences[LANGUAGE] ?: ""
        )
    }

    suspend fun saveFilterSettings(settings: FilterSettings) {
        context.dataStore.edit { preferences ->
            preferences[SORT_BY] = settings.sortBy
            preferences[ORDER] = settings.order
            preferences[LANGUAGE] = settings.language
        }
    }
}
