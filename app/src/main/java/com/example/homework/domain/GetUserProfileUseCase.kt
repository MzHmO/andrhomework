package com.example.homework.domain

import com.example.homework.data.models.UserProfile
import com.example.homework.data.repository.UserProfileRepository
import kotlinx.coroutines.flow.Flow

class GetUserProfileUseCase(private val repository: UserProfileRepository) {
    operator fun invoke(): Flow<UserProfile> {
        return repository.getUserProfile()
    }
}
