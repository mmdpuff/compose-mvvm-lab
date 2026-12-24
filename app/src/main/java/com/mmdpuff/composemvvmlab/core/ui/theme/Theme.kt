package io.github.kotlib.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun KotlibTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    language: TypographyLanguage = TypographyLanguage.English,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = rememberAppTypography(language = language)
    val extendedTypography = rememberExtendedTypography()

    CompositionLocalProvider(
        LocalExtendedTypography provides extendedTypography,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content,
            shapes = AppShapes,
        )
    }
}
