package com.assistent.jarvis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.assistent.jarvis.ui.ViewModel.MainViewModel
import com.assistent.jarvis.ui.screens.MainScreen


class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels{ MainViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val state by viewModel.state.collectAsStateWithLifecycle()
                MainScreen (state, onWake = viewModel::onWakeClicked)
            }
        }
    }
}