package com.example.playlistmaker.presentation.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playlistmaker.R

@Composable
fun SearchScreen(onNavigateBack: () -> Unit) {
    SearchContent(
        onNavigateBack = onNavigateBack,
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchContent(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
    viewModel: SearchViewModel = viewModel(
        factory = SearchViewModel.getViewModelFactory()
    )
) {
    var value by remember { mutableStateOf("") }
    val state by viewModel.searchScreenState.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(8.dp),
                title = {
                    Text(
                        text = stringResource(R.string.search_title),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable(
                            onClick = onNavigateBack
                        ),
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = stringResource(R.string.back_icon)
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
        ) {
            SearchTextField(
                value = value,
                onValueChange = { input ->
                    value = input
                },
                onClearClick = {
                    value = ""
                },
                onIconClick = { viewModel.search(value) }
            )
            when (state) {
                is SearchState.Initial -> {
                    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(stringResource(R.string.search_placeholder_initial))
                    }
                }

                is SearchState.Searching -> {
                    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is SearchState.Success -> {
                    val tracks = (state as SearchState.Success).list
                    LazyColumn(
                        modifier = modifier.fillMaxSize()
                    ) {
                        items(tracks.size) { index ->
                            TrackListItem(track = tracks[index])
                            HorizontalDivider(thickness = 0.5.dp)
                        }
                    }
                }

                is SearchState.Fail -> {
                    val error = (state as SearchState.Fail).error
                    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Ошибка: $error", color = Color.Red)
                    }
                }
            }
        }
    }
}