package com.mmdpuff.composemvvmlab.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.mmdpuff.composemvvmlab.R
import com.mmdpuff.composemvvmlab.lotties.AppLottie
import com.mmdpuff.composemvvmlab.viewmodel.manifest.ManifestViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onContinue: () -> Unit,
    viewModel: ManifestViewModel = koinViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val vr = "1.0.0"
    var isPlay by remember {
        mutableStateOf(0)
    }
    Scaffold { innerPadding ->
        AppLottie(
            replayKey = isPlay,
            source = LottieCompositionSpec.RawRes(R.raw.loading),
            onFinished = {

                if (uiState.manifest != null) {
                    onContinue()
                } else {
                    isPlay++
                }
            }
        )
//        when {
//
//
//            uiState.isLoading -> {
//                CircularProgressIndicator()
//            }
//
//            uiState.error != null -> {
//                Text(uiState.error ?: "")
//
//            }
//
//            uiState.manifest?.appVersion != vr -> {
//                UpdateBottomSheetComponent(onContinue = onContinue)
//
//            }
//
//            uiState.manifest != null -> {
//                onContinue()
//
//            }
//        }
    }
}


