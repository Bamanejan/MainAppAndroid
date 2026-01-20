package com.ejan.privacy_screen

import android.app.Activity
import android.view.WindowManager
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner


/// FLAG_SECURE is used to diable screenshot. You cannot show a custom UI in a screenshot while using FLAG_SECURE.
object PrivacyManager {
    fun enable(activity: Activity) {
        activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }

    fun disable(activity: Activity) {
        activity.window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }

    fun bind(activity: Activity): DefaultLifecycleObserver {
        return object : DefaultLifecycleObserver {
            override fun onResume(owner: LifecycleOwner) {
                enable(activity)
            }
            override fun onPause(owner: LifecycleOwner) {
                disable(activity)
            }
        }
    }
}

/// state to show popup screen after screenshot
class PrivacyController {
    private val _blocked = mutableStateOf(false)
    val blocked: State<Boolean> = _blocked

    fun showOverlay() {
        _blocked.value = true
    }

    fun dismissOverlay() {
        _blocked.value = false
    }
}