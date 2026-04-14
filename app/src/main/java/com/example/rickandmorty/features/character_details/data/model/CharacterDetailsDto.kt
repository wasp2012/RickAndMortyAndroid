package com.example.rickandmorty.features.character_details.data.model

import com.example.rickandmorty.features.character_details.domain.entity.CharacterDetailsEntity
import com.example.rickandmorty.features.character_details.domain.entity.CharacterLocationEntity
import com.example.rickandmorty.features.character_details.domain.entity.CharacterOriginEntity
import com.google.gson.annotations.SerializedName


data class CharacterDetailsDto(
    @SerializedName("created") val created: String,
    @SerializedName("episode") val episode: List<String>,
    @SerializedName("gender") val gender: String,
    @SerializedName("id") val id: Int,
    @SerializedName("image") val image: String,
    @SerializedName("location") val location: Location,
    @SerializedName("name") val name: String,
    @SerializedName("origin") val origin: Origin,
    @SerializedName("species") val species: String,
    @SerializedName("status") val status: String,
    @SerializedName("type") val type: String,
    @SerializedName("url") val url: String
)

data class Location(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)

data class Origin(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)

fun CharacterDetailsDto.toEntity(): CharacterDetailsEntity {
    return CharacterDetailsEntity(
        episode = this.episode,
        gender = this.gender,
        id = this.id,
        image = this.image,
        location = CharacterLocationEntity(
            this.location.name,
            this.location.url
        ),
        name = this.name,
        origin =
            CharacterOriginEntity(
                this.origin.name,
                this.origin.url
            ),
        species = this.species,
        status = this.status,
        type = this.type,
        url = this.url
    )
}


