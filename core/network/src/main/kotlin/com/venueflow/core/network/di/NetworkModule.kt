package com.venueflow.core.network.di

import com.google.ai.client.generativeai.GenerativeModel
import com.venueflow.core.network.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideGenerativeModel(): GenerativeModel {
        // API key should be in local.properties -> BuildConfig
        return GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = "REPLACE_WITH_API_KEY" 
        )
    }
}
