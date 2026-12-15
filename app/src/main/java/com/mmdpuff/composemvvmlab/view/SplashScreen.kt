package com.mmdpuff.composemvvmlab.view

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmdpuff.composemvvmlab.viewmodel.manifest.ManifestViewModel

@Composable
fun SplashScreen(modifier: Modifier = Modifier, onContinue: () -> Unit) {
    val vm: ManifestViewModel = viewModel()
    val uiState by vm.uiState.collectAsState()
    Scaffold { innerPadding ->

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.error != null -> {
                Text(uiState.error ?: "")

            }

            uiState.manifest != null -> {
                onContinue()
                
            }
        }
    }
}

