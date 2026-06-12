package com.softserveacademy.networking.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.softserveacademy.networking.domain.Pokemon

@Composable
fun PokemonCardState(
    viewModel: PokemonViewModel = viewModel(factory = PokemonViewModel.Factory),
    modifier: Modifier
) {
    val uiState = viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        viewModel.loadPikachu()
    }

    PokemonCard(uiState.value, modifier)
}

@Composable
fun PokemonCard(state: UIStateSealed, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when(state) {
            is UIStateSealed.Data -> {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.pokemon?.name?.replaceFirstChar { it.uppercase() }?.let {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Height: ${state.pokemon?.height}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "ID: ${state.pokemon?.id}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            is UIStateSealed.Error -> {
                Text(
                    text = "Error: ${state.msg}",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            is UIStateSealed.isLoading -> { CircularProgressIndicator() }
        }
    }
}


//@Preview(showBackground = true)
//@Composable
//@Composable
//fun PokemonCardPreview() {
//    PokemonCard(
//        state = UIState(
//            pokemon = Pokemon(name = "bulbasaur", height = 7, id = 1)
//        )
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PokemonCardLoadingPreview() {
//    PokemonCard(
//        state = UIState(isLoading = true)
//    )
//}

//@Preview(showBackground = true)
//@Composable
//fun PokemonCardErrorPreview() {
//    PokemonCard(
//        state = UIState(error = "Failed to load Pokemon")
//    )
//}
