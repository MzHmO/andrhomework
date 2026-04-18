package com.example.homework.di

import com.example.homework.data.repository.UserProfileRepository
import com.example.homework.data.repository.UserProfileRepositoryImpl
import com.example.homework.data.scheduler.ClassAlarmSchedulerImpl
import com.example.homework.domain.GetUserProfileUseCase
import com.example.homework.domain.SaveUserProfileUseCase
import com.example.homework.domain.scheduler.ClassAlarmScheduler
import com.example.homework.presentation.ProfileViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {
    single<ClassAlarmScheduler> { ClassAlarmSchedulerImpl(androidContext()) }

    single<UserProfileRepository> { UserProfileRepositoryImpl(androidContext()) }
    factory { GetUserProfileUseCase(get()) }
    factory { SaveUserProfileUseCase(get()) }

    viewModel { ProfileViewModel(get(), get(), get()) }
}
