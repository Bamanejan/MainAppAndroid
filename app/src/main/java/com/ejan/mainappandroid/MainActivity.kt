package com.ejan.mainappandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ejan.mainappandroid.ui.theme.MainAppAndroidTheme
import com.ejan.privacy_screen.PrivacyManager
import com.ejan.privacy_screen.PrivacyProtectedContent

class MainActivity : ComponentActivity() {

    private var isPrivacyEnabled by mutableStateOf(true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycle.addObserver(PrivacyManager.bind(this, onPrivacyChanged = { isPrivacyEnabled = it }))

        setContent {
            MainAppAndroidTheme {
                PrivacyProtectedContent(enabled = isPrivacyEnabled) {
                    Greeting("Android")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MainAppAndroidTheme {
        Greeting("Android")
    }
}
