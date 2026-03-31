package com.example.homework.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.homework.data.local.dao.FavoriteDao
import com.example.homework.data.local.entity.FavoriteEntity

@Database(entities = [FavoriteEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}
