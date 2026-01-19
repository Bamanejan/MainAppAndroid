package com.ejan.privacy_screen

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Box

@Composable
fun PrivacyProtectedContent(
    enabled: Boolean,
    content: @Composable () -> Unit
) {
    Box {
        content()
        if (enabled) {
            SecurityOverlay()
        }
    }
}
