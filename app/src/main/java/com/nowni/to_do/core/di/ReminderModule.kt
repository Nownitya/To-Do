package com.nowni.to_do.core.di

import com.nowni.to_do.data.reminder.ReminderScheduler
import com.nowni.to_do.data.reminder.ReminderSchedulerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ReminderModule {

    @Provides
    @Singleton
    fun provideReminderScheduler(
        scheduler: ReminderSchedulerImpl
    ): ReminderScheduler {
        return scheduler
    }
}