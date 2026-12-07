package com.example.baism_cw_03.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baism_cw_03.data.model.Morty
import com.example.baism_cw_03.data.model.api.RetrofitModule
import kotlinx.coroutines.launch

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Morty> = emptyList(),
    val selectedCharacter: Morty? = null,
    val error: String? = null
)

class MortyViewModel : ViewModel() {

    var uiState by mutableStateOf(CharacterUiState())
        private set

    fun loadCharacters() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                error = null
            )
            try {
                val response = RetrofitModule.api.getCharacters(page = 1)
                uiState = uiState.copy(
                    isLoading = false,
                    characters = response.results
                )
            } //try
            catch (
                e : Exception
            ) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Nieznany błąd"
                ) } //catch

        }//launch
    } //loadCharacters

    fun loadCharacter(id: Int) {
        viewModelScope.launch {

            uiState = uiState.copy(
                isLoading = true,
                error = null
            )
            try {
                val character = RetrofitModule.api.getCharacter(id)
                uiState = uiState.copy(
                    isLoading = false,
                    selectedCharacter = character
                )
            }//try
            catch (e : Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Nieznany błąd"
                ) }//catch
        }//launch
    }//loadcharacter
} //MortyViewModel