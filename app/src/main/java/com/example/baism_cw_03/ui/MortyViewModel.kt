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
    val error: String? = null,
    val currentPage: Int = 1,
    val totalPages: Int = 1,
    val hasPrev: Boolean = false,
    val hasNext: Boolean = false
)

class MortyViewModel : ViewModel() {

    var uiState by mutableStateOf(CharacterUiState())
        private set

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                error = null
            )
            try {
                val response = RetrofitModule.api.getCharacters(page)
                uiState = uiState.copy(
                    isLoading = false,
                    characters = response.results,
                    currentPage = page,
                    totalPages = response.info.pages,
                    hasPrev = response.info.prev != null,
                    hasNext = response.info.next != null,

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

    fun loadNextPage() {
        if (uiState.hasNext && !uiState.isLoading) {
            loadCharacters(uiState.currentPage + 1)
        }
    }//loadNextPage

    fun loadPrevPage() {
        if(uiState.hasPrev && !uiState.isLoading) {
            loadCharacters(uiState.currentPage - 1)
        }
    }//loadPrevPage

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