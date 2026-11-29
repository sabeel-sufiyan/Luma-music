package com.umaiz.luma.dev

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.umaiz.luma.ui.onboarding.BackendChoiceScreen
import com.umaiz.luma.ui.theme.LumaTheme

/**
 * The first screen of a new install, shown on its own without touching the
 * install's own choice: `adb shell am start -n com.umaiz.luma/.dev.SetupPreview`.
 * Picking a service just closes it.
 */
class SetupPreview : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LumaTheme(darkTheme = true) {
                BackendChoiceScreen(onChoose = { finish() })
            }
        }
    }
}
