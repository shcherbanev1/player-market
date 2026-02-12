package com.example.playermaker.screens.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playermaker.R
import com.example.playermaker.ui.theme.PlayerMakerTheme

class SettingsActivity: ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var switchChecked by remember { mutableStateOf(false) }
            PlayerMakerTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            modifier = Modifier.padding(8.dp),
                            title = {
                                Text(
                                    text = stringResource(R.string.settings_title),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Companion.SemiBold
                                )
                            },
                            navigationIcon = {
                                Icon(
                                    modifier = Modifier.clickable(
                                        onClick = { onBackPressedDispatcher.onBackPressed() }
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
                        Options(
                            onClick = {},
                            action = {
                                Switch(
                                    checked = switchChecked,
                                    onCheckedChange = { isChecked ->
                                        switchChecked = isChecked
                                    },
                                )
                            },
                            optionText = stringResource(R.string.dark_theme_option)
                        )
                        Options(
                            onClick = {},
                            action = {
                                Icon(
                                    modifier = Modifier.clickable(
                                        onClick = { /* Handle share action */ }
                                    ),
                                    painter = painterResource(R.drawable.ic_share),
                                    contentDescription = stringResource(R.string.share_icon),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            },
                            optionText = stringResource(R.string.share_option)
                        )
                        Options(
                            onClick = {},
                            action = {
                                Icon(
                                    modifier = Modifier.clickable(
                                        onClick = { /* Handle contact support action */ }
                                    ),
                                    painter = painterResource(R.drawable.ic_support),
                                    contentDescription = stringResource(R.string.support_icon),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            },
                            optionText = stringResource(R.string.contact_support_option)
                        )
                        Options(
                            onClick = {},
                            action = {
                                Icon(
                                    modifier = Modifier.clickable(
                                        onClick = { /* Handle agreement action */ }
                                    ),
                                    painter = painterResource(R.drawable.ic_arrow_forward),
                                    contentDescription = stringResource(R.string.arrow_icon),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            },
                            optionText = stringResource(R.string.agreement_option)
                        )
                    }
                }
            }
        }
    }
}