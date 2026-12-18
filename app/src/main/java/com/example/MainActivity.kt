package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.NoorViewModel
import com.example.ui.navigation.NoorAppRoot
import com.example.ui.theme.NoorRamadanTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NoorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            NoorRamadanTheme(
                themeMode = settings.themeMode,
                language = settings.language
            ) {
                NoorAppRoot(viewModel = viewModel)
            }
        }
    }
}
