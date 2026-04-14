package com.example.rickandmorty.features.characters.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.rickandmorty.features.characters.ui.view_model.CharactersViewModel

@Composable
fun CharactersScreen(
    viewModel: CharactersViewModel = hiltViewModel(),
    onCharacterClick: (Int) -> Unit,
) {
//    val state = viewModel.state.value
    val characters = viewModel.charactersFlow.collectAsLazyPagingItems()
    Scaffold(
        modifier = Modifier.fillMaxSize(),


        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .consumeWindowInsets(innerPadding)
            ) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(
                        count = characters.itemCount,
                    ) { index ->
                        val character = characters[index]
                        character?.let {
                            CharacterItem(
                                character = it,
                                modifier = Modifier.clickable { onCharacterClick(it.id) }
                            )
                        }
                    }
                }
                if (characters.loadState.refresh is LoadState.Loading) {
                    Loading()
                }
                if (characters.loadState.refresh is LoadState.Error) {
                    Error()
                }
            }
        },
    )

}

@Composable
fun BoxScope.Loading() {
    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
}

@Composable
fun BoxScope.Error() {
    Text(
        text = "Something Went Wrong",
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.align(Alignment.Center)
    )
}