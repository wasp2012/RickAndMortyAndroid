package com.example.rickandmorty.features.character_details.domain.use_case

import com.example.rickandmorty.features.character_details.domain.entity.CharacterDetailsEntity
import com.example.rickandmorty.features.character_details.domain.repository.CharacterDetailsRepo
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(private val characterDetailsRepo: CharacterDetailsRepo){

    suspend operator fun invoke(id:Int) : CharacterDetailsEntity {
        return characterDetailsRepo.getCharacterDetails(id)
    }

}
