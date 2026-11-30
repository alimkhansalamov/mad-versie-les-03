package com.example.mobileintro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileintro.ui.components.NotificationPermissionSection

@Composable
fun AboutScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text =
                "Mobile Application Development",
            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Text(
            text = "Native Android",
            style =
                MaterialTheme
                    .typography
                    .titleLarge
        )

        Text(
            text =
                "Kotlin + Jetpack Compose",
            style =
                MaterialTheme
                    .typography
                    .bodyLarge
        )

        Text(
            text =
                "Android 16 / API 36",
            style =
                MaterialTheme
                    .typography
                    .bodyLarge
        )

        HorizontalDivider()

        NotificationPermissionSection()

        OutlinedButton(
            onClick = onBack
        ) {
            Text("Terug")
        }
    }
}