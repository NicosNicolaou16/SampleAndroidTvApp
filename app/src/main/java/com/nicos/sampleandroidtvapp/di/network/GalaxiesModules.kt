package com.nicos.sampleandroidtvapp.di.network

import com.nicos.sampleandroidtvapp.domain.remote.galaxies_service.GalaxiesService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GalaxiesModules {
    private const val BASE_URL = "https://raw.githubusercontent.com/"

    @Provides
    @Singleton
    fun getGalaxiesList(retrofit: Retrofit): GalaxiesService {
        return retrofit.create(GalaxiesService::class.java)
    }

    @Provides
    @Singleton
    fun requestBuilder(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}