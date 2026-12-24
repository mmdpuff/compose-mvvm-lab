package io.github.kotlib.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

enum class TypographyLanguage {
    English,
    Persian
}

internal fun createTypography(
    fontFamily: FontFamily,
    language: TypographyLanguage
): Typography {

    val defaults = Typography()

    fun TextStyle.withAppFont(): TextStyle = copy(
        fontFamily = fontFamily,
        letterSpacing = when (language) {
            TypographyLanguage.English -> letterSpacing
            TypographyLanguage.Persian -> 0.sp
        }
    )

    return defaults.copy(
        displayLarge = defaults.displayLarge.withAppFont(),
        displayMedium = defaults.displayMedium.withAppFont(),
        displaySmall = defaults.displaySmall.withAppFont(),

        headlineLarge = defaults.headlineLarge.withAppFont(),
        headlineMedium = defaults.headlineMedium.withAppFont(),
        headlineSmall = defaults.headlineSmall.withAppFont(),

        titleLarge = defaults.titleLarge.withAppFont()
            .copy(fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
        titleMedium = defaults.titleMedium.withAppFont(),
        titleSmall = defaults.titleSmall.withAppFont(),

        bodyLarge = defaults.bodyLarge.withAppFont(),
        bodyMedium = defaults.bodyMedium.withAppFont(),
        bodySmall = defaults.bodySmall.withAppFont(),

        labelLarge = defaults.labelLarge.withAppFont(),
        labelMedium = defaults.labelMedium.withAppFont(),
        labelSmall = defaults.labelSmall.withAppFont()
    )
}

@Composable
internal fun rememberAppTypography(
    language: TypographyLanguage
): Typography {

    val fontFamily = when (language) {
        TypographyLanguage.English -> rememberInterFontFamily()
        TypographyLanguage.Persian -> rememberVazirmatnFontFamily()
    }

    return remember(fontFamily, language) {
        createTypography(
            fontFamily = fontFamily,
            language = language
        )
    }
}

@Immutable
data class ExtendedTypography(
    val codeLarge: TextStyle,
    val codeMedium: TextStyle,
    val codeSmall: TextStyle
)

internal val LocalExtendedTypography =
    staticCompositionLocalOf<ExtendedTypography> {
        error("ExtendedTypography is not provided")
    }

@Composable
internal fun rememberExtendedTypography(): ExtendedTypography {

    val monoFontFamily = rememberJetBrainsMonoFontFamily()

    return remember(monoFontFamily) {

        val baseStyle = TextStyle(
            fontFamily = monoFontFamily,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.sp
        )

        ExtendedTypography(
            codeLarge = baseStyle.copy(
                fontSize = 16.sp,
                lineHeight = 24.sp
            ),
            codeMedium = baseStyle.copy(
                fontSize = 14.sp,
                lineHeight = 24.sp
            ),
            codeSmall = baseStyle.copy(
                fontSize = 12.sp,
                lineHeight = 18.sp
            )
        )
    }
}
