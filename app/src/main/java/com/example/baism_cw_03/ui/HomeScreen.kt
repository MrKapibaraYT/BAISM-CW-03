package com.example.baism_cw_03.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baism_cw_03.data.model.Morty
import com.example.baism_cw_03.utlis.IDTextField

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: MortyViewModel = viewModel()
) {
    val state = viewModel.uiState
    var idText by remember { mutableStateOf("") }
    val id = idText.toIntOrNull()

    Column(
        modifier = modifier.fillMaxSize()
            .padding(16.dp),
    ) {
        IDTextField(
            value = idText,
            onValueChange = { idText = it },
            modifier = Modifier.weight(2.0f),
        )
        Button(
            onClick = { viewModel.loadCharacters() }
        ) {
            Text("Show all characters")
        }//Button
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.height(7.dp))

            Button(
                onClick = { id?.let { viewModel.loadCharacter(it) }},
                enabled = id != null,
            ) {
                Text("Show specific character")
            }//Button
        }//Row
        Spacer(Modifier.height(8.dp))

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(all = 30.dp))
        }

        state.error?.let {
            Text("Błąd: $it", color = MaterialTheme.colorScheme.error)
        }

        state.selectedCharacter?.let { MortyDetails(it) }
        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(2.0f)
        ) {
            items(
                state.characters,
                key = { it.id },
                ) { character ->
                Text(
                    text = "${character.id}. ${character.name}"
                )
            }//items
        }//LazyColumn

        Row(
            verticalAlignment = Alignment.Bottom,
        ) {
            Button(
                onClick = { viewModel.loadPrevPage() },
                enabled = state.hasPrev
            ) {
                Text("Back")
            }
            Spacer(modifier = Modifier.width(5.dp))

            Button(
                onClick = { viewModel.loadNextPage() },
                enabled = state.hasNext
            ) {
                Text("Next")
            }
        }
    }//Column
}//HomeScreen

@Composable
fun MortyDetails(character: Morty) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(character.name, style = MaterialTheme.typography.titleMedium)
            Text("Status: ${character.status}")
            Text("Species: ${character.species}")
            Text("Type: ${character.type.ifBlank { "None" }}")
            Text("Gender: ${character.gender}")
            Text("Origin: ${character.origin.name}")
            Text("Location: ${character.location.name}")
            Text("Episode size: ${character.episode.size}")
            Text("Created: ${character.created}")
        }
    }
}