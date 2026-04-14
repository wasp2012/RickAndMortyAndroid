package com.example.rickandmorty.features.characters.data.remote

import com.example.rickandmorty.features.characters.data.model.CharacterResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page:Int): CharacterResponseDto
}