package com.mmdpuff.composemvvmlab.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.airbnb.lottie.LottieComposition
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieClipSpec
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieAnimatable
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun AppLottie(
    source: LottieCompositionSpec,
    modifier: Modifier = Modifier,
    isPlaying: Boolean = true,
    iterations: Int = 1,
    speed: Float = 1f,
    reverseOnRepeat: Boolean = false,
    replayKey: Int = 0,
    startProgress: Float = 0f,
    endProgress: Float = 1f,
    manualProgress: Float? = null,
    contentScale: ContentScale = ContentScale.Fit,
    alignment: Alignment = Alignment.Center,
    onLoaded: (LottieComposition) -> Unit = {},
    onError: (Throwable) -> Unit = {},
    onProgress: ((Float) -> Unit)? = null,
    onFinished: () -> Unit = {}
) {
    require(iterations > 0)
    require(speed.isFinite() && speed != 0f)
    require(startProgress in 0f..1f)
    require(endProgress in 0f..1f)
    require(startProgress < endProgress)
    require(manualProgress == null || manualProgress.isFinite())

    val result = rememberLottieComposition(source)
    val composition = result.value
    val error = result.error

    val currentOnLoaded by rememberUpdatedState(onLoaded)
    val currentOnError by rememberUpdatedState(onError)
    val currentOnFinished by rememberUpdatedState(onFinished)
    val currentOnProgress by rememberUpdatedState(onProgress)

    LaunchedEffect(source, composition, error) {
        if (error != null) {
            currentOnError(error)
        } else if (composition != null) {
            currentOnLoaded(composition)
        }
    }

    key(
        source,
        replayKey,
        iterations,
        reverseOnRepeat,
        startProgress,
        endProgress
    ) {
        val player = rememberLottieAnimatable()

        var hasStarted by remember {
            mutableStateOf(false)
        }

        var hasFinished by remember {
            mutableStateOf(false)
        }

        val initialProgress = if (speed < 0f) {
            endProgress
        } else {
            startProgress
        }

        LaunchedEffect(
            composition,
            isPlaying,
            speed,
            manualProgress
        ) {
            val loaded = composition ?: return@LaunchedEffect

            if (manualProgress != null) {
                player.snapTo(
                    composition = loaded,
                    progress = manualProgress.coerceIn(
                        startProgress,
                        endProgress
                    )
                )

                hasStarted = true
                hasFinished = false

                return@LaunchedEffect
            }

            if (!isPlaying || hasFinished) {
                return@LaunchedEffect
            }

            val progress = if (hasStarted) {
                player.progress
            } else {
                initialProgress
            }

            hasStarted = true

            player.animate(
                composition = loaded,
                iterations = iterations,
                iteration = player.iteration,
                speed = speed,
                reverseOnRepeat = reverseOnRepeat,
                initialProgress = progress,
                clipSpec = LottieClipSpec.Progress(
                    startProgress,
                    endProgress
                )
            )

            if (iterations != LottieConstants.IterateForever) {
                hasFinished = true
                currentOnFinished()
            }
        }

        LaunchedEffect(player, composition, onProgress != null) {
            if (composition != null && onProgress != null) {
                snapshotFlow { player.progress }
                    .collect {
                        currentOnProgress?.invoke(it)
                    }
            }
        }

        LottieAnimation(
            composition = composition,
            progress = {
                when {
                    manualProgress != null ->
                        manualProgress.coerceIn(
                            startProgress,
                            endProgress
                        )

                    player.composition != null ->
                        player.progress

                    else -> initialProgress
                }
            },
            modifier = modifier,
            contentScale = contentScale,
            alignment = alignment
        )
    }
}
