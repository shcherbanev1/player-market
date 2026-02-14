package com.example.playermaker.presentation.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playermaker.R

@Composable
fun SearchScreen(onNavigateBack: () -> Unit) {
    SearchContent(onNavigateBack)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchContent(
    onNavigateBack: () -> Unit
) {
    var value by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(8.dp),
                title = {
                    Text(
                        text = stringResource(R.string.search_title),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Companion.SemiBold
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
            modifier = Modifier.padding(innerPadding)
                .padding(8.dp)
        ) {
            SearchTextField(
                value = value,
                onValueChange = { input ->
                    value = input
                },
                onClearClick = {
                    value = ""
                }
            )
        }
    }
}