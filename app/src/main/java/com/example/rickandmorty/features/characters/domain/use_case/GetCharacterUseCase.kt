package com.example.rickandmorty.features.characters.domain.use_case

import androidx.paging.PagingData
import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity
import com.example.rickandmorty.features.characters.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(private val characterRepository: CharacterRepository) {

    operator fun invoke(): Flow<PagingData<CharacterEntity>> {
        return characterRepository.getAllCharacters()
    }
}
