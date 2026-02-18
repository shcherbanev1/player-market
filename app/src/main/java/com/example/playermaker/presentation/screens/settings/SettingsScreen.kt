package com.example.playermaker.presentation.screens.settings

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.playermaker.R
import com.example.playermaker.presentation.MainActivity
import com.example.playermaker.presentation.screens.main.MainScreen

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    SettingsContent(
        onNavigateBack = onNavigateBack
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsContent(
    onNavigateBack: () -> Unit
) {
    var switchChecked by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val sampleMessage = stringResource(R.string.sample_message_intent)
    val email = stringResource(R.string.student_email)
    val emailSubject = stringResource(R.string.playlist_maker_subject)
    val emailMessage = stringResource(R.string.playermaker_extra_text)
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(8.dp),
                title = {
                    Text(
                        text = stringResource(R.string.settings_title),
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
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Options(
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
                action = {
                    Icon(
                        modifier = Modifier
                            .clickable(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            sampleMessage
                                        )
                                    }
                                    context.startActivity(intent)
                                }
                            )
                            .size(20.dp),
                        painter = painterResource(R.drawable.ic_share),
                        contentDescription = stringResource(R.string.share_icon),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                },
                optionText = stringResource(R.string.share_option)
            )
            Options(
                action = {
                    Icon(
                        modifier = Modifier
                            .clickable(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                                        data = "mailto:".toUri()
                                        putExtra(
                                            Intent.EXTRA_EMAIL,
                                            arrayOf(email)
                                        )
                                        putExtra(
                                            Intent.EXTRA_SUBJECT,
                                            emailSubject
                                        )
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            emailMessage
                                        )
                                    }
                                    context.startActivity(intent)
                                }
                            )
                            .size(20.dp),
                        painter = painterResource(R.drawable.ic_support),
                        contentDescription = stringResource(R.string.support_icon),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                },
                optionText = stringResource(R.string.contact_support_option)
            )
            Options(
                action = {
                    Icon(
                        modifier = Modifier
                            .clickable(
                                onClick = {
                                    val intent = Intent(
                                        Intent.ACTION_VIEW,
                                        context.getString(R.string.legal_offer_link).toUri()
                                    )
                                    context.startActivity(intent)
                                }
                            )
                            .size(16.dp),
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
