package com.antareza.core.base.di

import com.antareza.core.base.dispatcher.DefaultDispatcherProvider
import com.antareza.core.base.dispatcher.DispatcherProvider
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import dagger.Module

@Module
@InstallIn(SingletonComponent::class)
object CoroutineModule {

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider = DefaultDispatcherProvider()
}