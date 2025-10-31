package com.abdelmageed.planradartask.data.di

import com.abdelmageed.planradartask.data.repositories.CityRepositoryImpl
import com.abdelmageed.planradartask.domain.repo.CityRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoriesModule {

    @Provides
    @Singleton
    fun provideCityRepository(httpClient: HttpClient): CityRepository =
        CityRepositoryImpl(httpClient)

}