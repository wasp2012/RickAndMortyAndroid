package com.example.rickandmorty.features.characters.ui.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity
import com.example.rickandmorty.features.characters.domain.use_case.GetCharacterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharacterUseCase: GetCharacterUseCase
) : ViewModel() {
    private val _state = mutableStateOf(CharactersState())
    val state: State<CharactersState> = _state

    val charactersFlow: Flow<PagingData<CharacterEntity>> =
        getCharacterUseCase().cachedIn(viewModelScope)

    init {
//        getCharacters()
    }

//    private fun getCharacters() {
//        viewModelScope.launch {
//            _state.value = _state.value.copy(isLoading = true)
//            try {
//                val characters = getCharacterUseCase(1)
//                _state.value = _state.value.copy(isLoading = false, characters = characters)
//            } catch (e: Exception) {
//                _state.value =
//                    _state.value.copy(isLoading = false, error = e.message ?: "Unknown error")
//            }
//        }
//    }
}