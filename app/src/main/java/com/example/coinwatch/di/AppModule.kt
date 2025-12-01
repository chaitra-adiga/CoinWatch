package com.example.coinwatch.di

import com.example.coinwatch.data.remote.CoinGeckoApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    // LOGIC: @InstallIn(SingletonComponent::class)
    // This means: "These instructions are valid as long as the Application is alive."
    // If we used 'ActivityComponent', these objects would be destroyed when the screen closes.
    // Since we need the API for the whole app life, we use SingletonComponent.

    @Provides
    @Singleton
    fun provideCoinGeckoApi(): CoinGeckoApi{
        return Retrofit.Builder()
            .baseUrl("<https://api.coingecko.com/api/v3>")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinGeckoApi::class.java)
        // LOGIC: The Recipe
        // 1. Create Retrofit instance
        // 2. Set the Base URL
        // 3. Add the Converter (Gson) to convert JSON -> CoinDto
        // 4. .create() actually generates the implementation of our Interface.

    }
}