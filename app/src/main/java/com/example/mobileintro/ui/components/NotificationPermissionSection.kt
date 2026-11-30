package com.example.mobileintro.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@Composable
fun NotificationPermissionSection() {

    val context =
        LocalContext.current

    val needsRuntimePermission =
        Build.VERSION.SDK_INT >=
                Build.VERSION_CODES.TIRAMISU

    var isGranted by remember {

        mutableStateOf(
            !needsRuntimePermission ||
                    ContextCompat
                        .checkSelfPermission(
                            context,
                            Manifest.permission
                                .POST_NOTIFICATIONS
                        ) ==
                    PackageManager
                        .PERMISSION_GRANTED
        )
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts
                    .RequestPermission()
        ) { granted ->

            isGranted = granted
        }

    Column(
        verticalArrangement =
            Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text =
                "Notification permission",
            style =
                MaterialTheme
                    .typography
                    .titleMedium
        )

        Text(
            text =
                when {
                    !needsRuntimePermission ->
                        "Geen runtime-toestemming nodig op deze Androidversie."

                    isGranted ->
                        "Toestemming gegeven."

                    else ->
                        "Nog geen toestemming."
                }
        )

        if (
            needsRuntimePermission &&
            !isGranted
        ) {
            Button(
                onClick = {
                    permissionLauncher
                        .launch(
                            Manifest
                                .permission
                                .POST_NOTIFICATIONS
                        )
                }
            ) {
                Text(
                    "Toestemming vragen"
                )
            }
        }
    }
}