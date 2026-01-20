package com.ejan.mainappandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.ejan.mainappandroid.ui.theme.MainAppAndroidTheme
import com.ejan.privacy_screen.PrivacyController
import com.ejan.privacy_screen.PrivacyManager
import com.ejan.privacy_screen.PrivacyProtectedContent

class MainActivity : ComponentActivity() {

    private val privacyController = PrivacyController()
    private var isInBackground = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onPause(owner: LifecycleOwner) {
                isInBackground = true
            }

            override fun onResume(owner: LifecycleOwner) {
                isInBackground = false
            }
        })

        lifecycle.addObserver(PrivacyManager.bind(this))

        setContent {
            MainAppAndroidTheme {
                PrivacyProtectedContent(
                    isBlocked = privacyController.blocked.value,
                    onDismiss = { privacyController.dismissOverlay() }
                ) {
                    MainScreen()
                }
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)

        if (!hasFocus && !isInBackground) {
            // Likely screenshot UI
            privacyController.showOverlay()
        }
    }
}


@Composable
fun MainScreen() {
    // Define your gradient colors
    val gradientColors = listOf(Color(0xFF6200EE), Color(0xFF03DAC5))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = gradientColors)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            // App Title
            Text(
                text = "Main App",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    letterSpacing = 2.sp
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Greeting Message
            Greeting(message = "Trigger ADB command for screenshot.\nYou will see the privacy popup!")
        }
    }
}

@Composable
fun Greeting(message: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello Baman!\n$message",
        style = MaterialTheme.typography.bodyLarge.copy(
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 18.sp,
            lineHeight = 26.sp,
            textAlign = TextAlign.Center
        ),
        modifier = modifier
    )
}



