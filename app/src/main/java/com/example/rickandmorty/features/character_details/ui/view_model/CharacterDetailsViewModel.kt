package com.example.rickandmorty.features.character_details.ui.view_model

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.core.navigation.Screen
import com.example.rickandmorty.features.character_details.domain.use_case.GetCharacterDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    private val getCharacterDetailsUseCase: GetCharacterDetailsUseCase,
    savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    private val _state = mutableStateOf(CharacterDetailsState())
    val state: State<CharacterDetailsState> = _state

    init {
        val id: Int? = savedStateHandle[Screen.CharacterDetails.ARG_ID]
        id?.let { getCharacterDetails(it) } ?: run {
            _state.value = _state.value.copy(error = "Character ID not found")
        }
    }

    private fun getCharacterDetails(id: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val characterDetails = getCharacterDetailsUseCase(id)
                _state.value =
                    _state.value.copy(isLoading = false, characterDetails = characterDetails)

            } catch (e: Exception) {
                _state.value =
                    _state.value.copy(isLoading = false, error = "Unknown error ${e.message}")
            }
        }
    }
}