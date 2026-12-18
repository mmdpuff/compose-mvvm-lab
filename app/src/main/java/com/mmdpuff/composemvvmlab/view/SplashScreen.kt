package com.mmdpuff.composemvvmlab.view

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmdpuff.composemvvmlab.components.UpdateBottomSheetComponent
import com.mmdpuff.composemvvmlab.viewmodel.manifest.ManifestViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(modifier: Modifier = Modifier, onContinue: () -> Unit) {
    val vm: ManifestViewModel = viewModel()
    val uiState by vm.uiState.collectAsState()
    val vr = "1.0.1"
    Scaffold { innerPadding ->

        when {


            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.error != null -> {
                Text(uiState.error ?: "")

            }

            uiState.manifest?.appVersion != vr -> {
                UpdateBottomSheetComponent(onContinue = onContinue)

            }

            uiState.manifest != null -> {
                onContinue()

            }
        }
    }
}


