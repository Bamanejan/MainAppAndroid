package com.ejan.privacy_screen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SecurityOverlay(
    message: String = "Screenshot disabled for security reasons",
    onDismiss: () -> Unit = {} // Lambda for the close action
) {
    val redGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFE53935),
            Color(0xFF8E0000),
            Color(0xFF1A0000)
        )
    )

    // Box allows us to place the Icon on top of the Column
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(redGradient)
    ) {
        // --- 1. Top Right Close Button ---

        IconButton(
            onClick = onDismiss,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 32.dp, end = 4.dp) // Space from the screen corner
                .size(80.dp) // The total clickable area
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Dismiss Overlay",
                tint = Color.White,
                modifier = Modifier
                    .padding(12.dp) // This adds internal padding to make the "X" look smaller/nicer inside the 64dp box
                    .fillMaxSize()
            )
        }

        // --- 2. Main Center Content ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 40.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Shield,
                contentDescription = "Security Shield Icon",
                tint = Color.White,
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = message.uppercase(),
                color = Color.White,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 36.sp,
                    letterSpacing = 1.5.sp
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "PROTECTED BY e-jan",
                color = Color.White.copy(alpha = 0.6f),
                style = MaterialTheme.typography.labelLarge,
                letterSpacing = 4.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SecurityOverlayPreview() {
    SecurityOverlay(onDismiss = {})
}