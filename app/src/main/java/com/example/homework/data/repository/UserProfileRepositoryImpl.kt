package com.example.homework.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.homework.data.models.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userProfileDataStore: DataStore<Preferences> by preferencesDataStore(name = "user_profile")

class UserProfileRepositoryImpl(private val context: Context) : UserProfileRepository {

    companion object {
        val FULL_NAME_KEY = stringPreferencesKey("user_full_name")
        val JOB_TITLE_KEY = stringPreferencesKey("user_job_title")
        val RESUME_URL_KEY = stringPreferencesKey("user_resume_url")
        val AVATAR_URI_KEY = stringPreferencesKey("user_avatar_uri")
        val FAVORITE_CLASS_TIME_KEY = stringPreferencesKey("user_favorite_class_time")
    }

    override fun getUserProfile(): Flow<UserProfile> {
        return context.userProfileDataStore.data.map { preferences ->
            UserProfile(
                fullName = preferences[FULL_NAME_KEY] ?: "",
                jobTitle = preferences[JOB_TITLE_KEY] ?: "",
                resumeUrl = preferences[RESUME_URL_KEY] ?: "",
                avatarUri = preferences[AVATAR_URI_KEY] ?: "",
                favoriteClassTime = preferences[FAVORITE_CLASS_TIME_KEY] ?: ""
            )
        }
    }

    override suspend fun saveUserProfile(profile: UserProfile) {
        context.userProfileDataStore.edit { preferences ->
            preferences[FULL_NAME_KEY] = profile.fullName
            preferences[JOB_TITLE_KEY] = profile.jobTitle
            preferences[RESUME_URL_KEY] = profile.resumeUrl
            preferences[AVATAR_URI_KEY] = profile.avatarUri
            preferences[FAVORITE_CLASS_TIME_KEY] = profile.favoriteClassTime
        }
    }
}
