package com.example.rickandmorty.core.navigation

sealed class Screen(val route:String){
    object CharactersList : Screen("characters_list")

    object CharacterDetails : Screen("character_details/{characterId}"){
        const val ARG_ID = "characterId"
        fun passId(id:Int):String{
            return "Character_details/$id"
        }
    }

}

