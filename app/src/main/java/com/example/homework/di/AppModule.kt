package com.example.homework.di

import com.example.homework.data.remote.api.GithubApi
import com.example.homework.data.repository.GithubRepository
import com.example.homework.data.repository.GithubRepositoryImpl
import com.example.homework.data.repository.FilterRepository
import com.example.homework.presentation.cache.FilterBadgeCache
import com.example.homework.data.local.AppDatabase
import com.example.homework.data.repository.FavoritesRepository
import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import com.example.homework.domain.GetReadmeUseCase
import com.example.homework.domain.GetRepositoryUseCase
import com.example.homework.domain.SearchRepositoriesUseCase
import com.example.homework.presentation.RepoViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import com.example.homework.data.repository.UserProfileRepository
import com.example.homework.data.repository.UserProfileRepositoryImpl
import com.example.homework.domain.GetUserProfileUseCase
import com.example.homework.domain.SaveUserProfileUseCase
import com.example.homework.presentation.ProfileViewModel
import com.example.homework.domain.scheduler.ClassAlarmScheduler
import com.example.homework.data.scheduler.ClassAlarmSchedulerImpl
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single {
        get<Retrofit>().create(GithubApi::class.java)
    }

    single<GithubRepository> {
        GithubRepositoryImpl(get())
    }

    factory { SearchRepositoriesUseCase(get()) }
    factory { GetRepositoryUseCase(get()) }
    factory { GetReadmeUseCase(get()) }

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "homework_db"
        ).build()
    }

    single { get<AppDatabase>().favoriteDao() }
    
    single { FavoritesRepository(get()) }
    
    single { FilterRepository(androidContext()) }
    
    single { FilterBadgeCache() }

    single<ClassAlarmScheduler> { ClassAlarmSchedulerImpl(androidContext()) }

    single<UserProfileRepository> { UserProfileRepositoryImpl(androidContext()) }
    factory { GetUserProfileUseCase(get()) }
    factory { SaveUserProfileUseCase(get()) }

    viewModel { RepoViewModel(get(), get(), get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get(), get()) }
    viewModel { com.example.homework.presentation.FilterViewModel(get(), get()) }
    viewModel { com.example.homework.presentation.FavoritesViewModel(get()) }
}
