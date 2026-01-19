package com.ejan.privacy_screen

import android.app.Activity
import android.view.WindowManager
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

object PrivacyManager {

    fun enable(activity: Activity) {
        activity.window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }

    fun disable(activity: Activity) {
        activity.window.clearFlags(
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }

    /**
     * Lifecycle-aware helper
     */
    fun bind(activity: Activity, onPrivacyChanged: (Boolean) -> Unit): DefaultLifecycleObserver {
        return object : DefaultLifecycleObserver {
            override fun onResume(owner: LifecycleOwner) {
                enable(activity)
                onPrivacyChanged(true)
            }

            override fun onPause(owner: LifecycleOwner) {
                disable(activity)
                onPrivacyChanged(false)
            }
        }
    }
}
