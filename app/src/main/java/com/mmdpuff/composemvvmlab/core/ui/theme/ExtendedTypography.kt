package io.github.kotlib.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

val MaterialTheme.extendedTypography: ExtendedTypography
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedTypography.current  
