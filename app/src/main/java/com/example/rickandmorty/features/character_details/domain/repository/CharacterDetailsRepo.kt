package com.example.rickandmorty.features.character_details.domain.repository

import com.example.rickandmorty.features.character_details.domain.entity.CharacterDetailsEntity

interface CharacterDetailsRepo {
    suspend fun getCharacterDetails(id: Int): CharacterDetailsEntity
}