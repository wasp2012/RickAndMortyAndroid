package com.example.rickandmorty.features.characters.domain.repository

import androidx.paging.PagingData
import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getAllCharacters(): Flow<PagingData<CharacterEntity>>
}