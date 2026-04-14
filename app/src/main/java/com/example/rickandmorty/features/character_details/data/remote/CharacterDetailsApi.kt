package com.example.rickandmorty.features.character_details.data.remote

import com.example.rickandmorty.features.character_details.data.model.CharacterDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CharacterDetailsApi {
    @GET("character/{id}")
    suspend fun getCharacterDetails(@Path("id") id:Int) : CharacterDetailsDto
}