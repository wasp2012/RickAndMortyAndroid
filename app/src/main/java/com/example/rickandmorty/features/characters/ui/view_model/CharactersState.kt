package com.example.rickandmorty.features.characters.ui.view_model

import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity

data class CharactersState (
    val isLoading: Boolean = false,
    val characters: List<CharacterEntity> = emptyList(),
    val error: String = ""
)
