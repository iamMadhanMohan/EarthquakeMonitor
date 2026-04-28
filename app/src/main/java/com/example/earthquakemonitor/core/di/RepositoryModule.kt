package com.example.earthquakemonitor.core.di

import com.example.earthquakemonitor.core.util.DefaultDispatcherProvider
import com.example.earthquakemonitor.core.util.DispatcherProvider
import com.example.earthquakemonitor.data.repository.EarthquakeRepositoryImpl
import com.example.earthquakemonitor.domain.repository.EarthquakeRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindEarthquakeRepository(impl: EarthquakeRepositoryImpl): EarthquakeRepository

    companion object {
        @Provides
        @Singleton
        fun provideDispatcherProvider(): DispatcherProvider = DefaultDispatcherProvider()
    }
}
