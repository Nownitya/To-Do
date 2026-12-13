package com.nowni.to_do.presentation.task.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.nowni.to_do.BuildConfig
import com.nowni.to_do.R
import com.nowni.to_do.domain.model.ThemeMode
import com.nowni.to_do.presentation.task.ui.component.SettingsSection
import com.nowni.to_do.presentation.task.ui.component.ThemeSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    onThemeSelected: (ThemeMode) -> Unit,
    onBack: () -> Unit

) {
    val uriHandler = LocalUriHandler.current
    val privacyPolicyUrl = stringResource(R.string.privacy_policy_url)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            SettingsSection(title = "Appearance")

            ThemeSection(
                selectedTheme = themeMode,
                onThemeSelected = onThemeSelected
            )

            SettingsSection(title = "About")

            ListItem(
                headlineContent = {
                    Text("App Name")
                },
                supportingContent = {
                    Text("ToDo")
                }
            )

            ListItem(
                headlineContent = {
                    Text("Version")
                },
                supportingContent = {
                    Text(BuildConfig.VERSION_NAME)
                }
            )

            ListItem(
                modifier = Modifier.clickable(role = Role.Button) {
                    uriHandler.openUri(privacyPolicyUrl)
                },
                headlineContent = { Text(stringResource(R.string.privacy_policy)) }
            )
        }
    }
}
