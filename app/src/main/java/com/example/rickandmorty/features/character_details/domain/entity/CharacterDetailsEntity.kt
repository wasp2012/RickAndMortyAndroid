package com.example.rickandmorty.features.character_details.domain.entity



data class CharacterDetailsEntity(

    val episode: List<String>,
    val gender: String,
    val id: Int,
    val image: String,
    val location: CharacterLocationEntity,
    val name: String,
    val origin: CharacterOriginEntity,
    val species: String,
    val status: String,
    val type: String,
    val url: String

)


data class CharacterLocationEntity(val name: String, val url: String)
data class CharacterOriginEntity(val name: String, val url: String)