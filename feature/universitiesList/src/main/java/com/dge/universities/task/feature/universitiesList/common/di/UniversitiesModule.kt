package com.dge.universities.task.feature.universitiesList.common.di

import com.dge.universities.task.feature.universitiesList.data.remote.api.UniversityService
import com.dge.universities.task.feature.universitiesList.data.remote.source.RemoteUniversitiesSource
import com.dge.universities.task.feature.universitiesList.data.remote.source.UniversitiesSource
import com.dge.universities.task.feature.universitiesList.data.repository.UniversitiesRepositoryImpl
import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object UniversitiesServiceModule {
    @Provides
    @Singleton
    fun providesUniversityService(retrofit: Retrofit): UniversityService =
        retrofit.create(UniversityService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class UniversitiesModule {
    @Binds
    @Singleton
    abstract fun bindUniversitiesSource(remoteUniversitiesSource: RemoteUniversitiesSource): UniversitiesSource

    @Binds
    @Singleton
    abstract fun bindUniversitiesRepository(
        universitiesRepositoryImpl: UniversitiesRepositoryImpl,
    ): UniversitiesRepository
}
