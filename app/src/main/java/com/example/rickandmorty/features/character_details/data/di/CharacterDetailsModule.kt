package com.example.rickandmorty.features.character_details.data.di

import com.example.rickandmorty.features.character_details.data.remote.CharacterDetailsApi
import com.example.rickandmorty.features.character_details.data.repository.CharacterDetailsRepoImpl
import com.example.rickandmorty.features.character_details.domain.repository.CharacterDetailsRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CharacterDetailsModule {

    @Binds
    @Singleton
    abstract fun bindCharacterDetailsRepo(characterDetailsRepoImpl: CharacterDetailsRepoImpl): CharacterDetailsRepo

    companion object {
        @Provides
        @Singleton
        fun provideCharacterDetailsApi(retrofit: Retrofit) : CharacterDetailsApi {
            return retrofit.create(CharacterDetailsApi::class.java)
        }
    }
}