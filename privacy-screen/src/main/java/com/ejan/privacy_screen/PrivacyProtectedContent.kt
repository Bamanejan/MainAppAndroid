package com.ejan.privacy_screen

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.runtime.State
@Composable
fun PrivacyProtectedContent(
    isBlocked: Boolean,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        content()

        if (isBlocked) {
            SecurityOverlay(onDismiss = onDismiss)
        }
    }
}