package com.example.rickandmorty.features.characters.data.model

import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity
import com.google.gson.annotations.SerializedName

data class CharacterResponseDto(
    @SerializedName("info") val info: InfoDto,
    @SerializedName("results") val results: List<CharacterDto>
)

data class InfoDto(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: LocationShortDto,
    val location: LocationShortDto,
    val image: String,
    val episode: List<String>?,
    val url: String,
    val created: String
)

data class LocationShortDto(
    val name: String,
    val url: String,
)

fun CharacterDto.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = this.id,
        name = this.name,
        status = this.status,
        type = this.type,
        species = this.species,
        gender = this.gender,
        originName = this.origin.name,
        locationName = this.location.name,
        episodes = this.episode?: emptyList(),
        imageUrl = this.image,
    )
}
