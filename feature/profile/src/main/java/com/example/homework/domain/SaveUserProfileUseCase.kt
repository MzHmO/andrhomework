package com.example.homework.domain

import com.example.homework.data.models.UserProfile
import com.example.homework.data.repository.UserProfileRepository

class SaveUserProfileUseCase(private val repository: UserProfileRepository) {
    suspend operator fun invoke(profile: UserProfile) {
        repository.saveUserProfile(profile)
    }
}
