package com.example.rickandmorty.features.character_details.data.repository

import com.example.rickandmorty.features.character_details.data.model.toEntity
import com.example.rickandmorty.features.character_details.data.remote.CharacterDetailsApi
import com.example.rickandmorty.features.character_details.domain.entity.CharacterDetailsEntity
import com.example.rickandmorty.features.character_details.domain.repository.CharacterDetailsRepo
import javax.inject.Inject

class CharacterDetailsRepoImpl @Inject constructor(
    private val api: CharacterDetailsApi
) : CharacterDetailsRepo {
    override suspend fun getCharacterDetails(id: Int): CharacterDetailsEntity {
        return api.getCharacterDetails(id).toEntity()
    }
}
