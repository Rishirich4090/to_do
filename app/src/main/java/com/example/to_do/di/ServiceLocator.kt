package com.example.to_do.di

import android.content.Context
import com.example.to_do.data.repository.TaskRepository
import com.example.to_do.data.settings.SettingsRepository

object ServiceLocator {
    fun provideTaskRepository(context: Context): TaskRepository = TaskRepository.getInstance(context)
    fun provideSettingsRepository(context: Context): SettingsRepository = SettingsRepository.getInstance(context)
}
