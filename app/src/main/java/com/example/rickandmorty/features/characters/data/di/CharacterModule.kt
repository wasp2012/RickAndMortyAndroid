package com.example.rickandmorty.features.characters.data.di

import com.example.rickandmorty.features.characters.data.remote.CharacterApi
import com.example.rickandmorty.features.characters.data.repository.CharacterRepositoryImpl
import com.example.rickandmorty.features.characters.domain.repository.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CharacterModule {
    @Binds
    @Singleton
    abstract fun bindCharacterRepository(characterRepositoryImpl: CharacterRepositoryImpl): CharacterRepository

    companion object {
        @Provides
        @Singleton
        fun provideCharacterApi(retrofit: Retrofit): CharacterApi {
            return retrofit.create(CharacterApi::class.java)
        }
    }
}