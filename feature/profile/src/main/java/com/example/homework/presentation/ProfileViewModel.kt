package com.example.homework.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework.data.models.UserProfile
import com.example.homework.domain.GetUserProfileUseCase
import com.example.homework.domain.SaveUserProfileUseCase
import com.example.homework.domain.scheduler.ClassAlarmScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val saveUserProfileUseCase: SaveUserProfileUseCase,
    private val alarmScheduler: ClassAlarmScheduler
) : ViewModel() {

    private val _profileState = MutableStateFlow(UserProfile())
    val profileState: StateFlow<UserProfile> = _profileState.asStateFlow()

    init {
        viewModelScope.launch {
            getUserProfileUseCase().collect { profile ->
                _profileState.value = profile
            }
        }
    }

    fun saveProfile(profile: UserProfile) {
        if (profile.favoriteClassTime.isNotBlank() && profile.favoriteClassTime.matches(Regex("^([01]\\d|2[0-3]):([0-5]\\d)$"))) {
            alarmScheduler.schedule(profile.favoriteClassTime, profile.fullName.ifBlank { "Студент" })
        } else {
            alarmScheduler.cancel()
        }
        viewModelScope.launch {
            saveUserProfileUseCase(profile)
        }
    }
}
