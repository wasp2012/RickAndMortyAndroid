package com.example.rickandmorty.features.character_details.ui.view_model

import com.example.rickandmorty.features.character_details.domain.entity.CharacterDetailsEntity

data class CharacterDetailsState (
    val isLoading:Boolean = false,
    val characterDetails: CharacterDetailsEntity? = null,
    val error:String = "",
)