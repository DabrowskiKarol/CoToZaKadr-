package com.cotozakadr.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.presentation.root.RootViewModel
import com.cotozakadr.app.ui.theme.CotoZaKadrTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: RootViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            CotoZaKadrTheme(themeMode = settings.themeMode) {
                SideEffect {
                    viewModel.syncLocale(settings.language)
                }
                CotoZaKadrRoot(viewModel = viewModel)
            }
        }
    }
}
