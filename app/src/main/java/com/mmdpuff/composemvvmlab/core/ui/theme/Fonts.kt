package io.github.kotlib.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.mmdpuff.composemvvmlab.R

@Composable
internal fun rememberInterFontFamily(): FontFamily {
    val fonts = listOf(
        Font(R.font.inter_thin, FontWeight.Thin),
        Font(R.font.inter_extra_light, FontWeight.ExtraLight),
        Font(R.font.inter_light, FontWeight.Light),
        Font(R.font.inter_regular, FontWeight.Normal),
        Font(R.font.inter_medium, FontWeight.Medium),
        Font(R.font.inter_semi_bold, FontWeight.SemiBold),
        Font(R.font.inter_bold, FontWeight.Bold),
        Font(R.font.inter_extra_bold, FontWeight.ExtraBold),
        Font(R.font.inter_black, FontWeight.Black),

        Font(
            R.font.inter_thin_italic,
            FontWeight.Thin,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_extra_light_italic,
            FontWeight.ExtraLight,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_light_italic,
            FontWeight.Light,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_italic,
            FontWeight.Normal,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_medium_italic,
            FontWeight.Medium,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_semi_bold_italic,
            FontWeight.SemiBold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_bold_italic,
            FontWeight.Bold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_extra_bold_italic,
            FontWeight.ExtraBold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_black_italic,
            FontWeight.Black,
            FontStyle.Italic
        )
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}

@Composable
internal fun rememberVazirmatnFontFamily(): FontFamily {
    val fonts = listOf(
        Font(R.font.vazirmatn_thin, FontWeight.Thin),
        Font(R.font.vazirmatn_extra_light, FontWeight.ExtraLight),
        Font(R.font.vazirmatn_light, FontWeight.Light),
        Font(R.font.vazirmatn_regular, FontWeight.Normal),
        Font(R.font.vazirmatn_medium, FontWeight.Medium),
        Font(R.font.vazirmatn_semi_bold, FontWeight.SemiBold),
        Font(R.font.vazirmatn_bold, FontWeight.Bold),
        Font(R.font.vazirmatn_extra_bold, FontWeight.ExtraBold),
        Font(R.font.vazirmatn_black, FontWeight.Black)
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}

@Composable
internal fun rememberJetBrainsMonoFontFamily(): FontFamily {
    val fonts = listOf(
        Font(R.font.jet_brains_mono_thin, FontWeight.Thin),
        Font(R.font.jet_brains_mono_extra_light, FontWeight.ExtraLight),
        Font(R.font.jet_brains_mono_light, FontWeight.Light),
        Font(R.font.jet_brains_mono_regular, FontWeight.Normal),
        Font(R.font.jet_brains_mono_medium, FontWeight.Medium),
        Font(R.font.jet_brains_mono_semi_bold, FontWeight.SemiBold),
        Font(R.font.jet_brains_mono_bold, FontWeight.Bold),
        Font(R.font.jet_brains_mono_extra_bold, FontWeight.ExtraBold),

        Font(
            R.font.jet_brains_mono_thin_italic,
            FontWeight.Thin,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_extra_light_italic,
            FontWeight.ExtraLight,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_light_italic,
            FontWeight.Light,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_italic,
            FontWeight.Normal,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_medium_italic,
            FontWeight.Medium,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_semi_bold_italic,
            FontWeight.SemiBold,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_bold_italic,
            FontWeight.Bold,
            FontStyle.Italic
        ),
        Font(
            R.font.jet_brains_mono_extra_bold_italic,
            FontWeight.ExtraBold,
            FontStyle.Italic
        )
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}
/**
 * Material 3 Typography Scale
 *
 * Display:
 * Large  = 57sp / 64sp
 * Medium = 45sp / 52sp
 * Small  = 36sp / 44sp
 *
 * Headline:
 * Large  = 32sp / 40sp
 * Medium = 28sp / 36sp
 * Small  = 24sp / 32sp
 *
 * Title:
 * Large  = 22sp / 28sp
 * Medium = 16sp / 24sp
 * Small  = 14sp / 20sp
 *
 * Body:
 * Large  = 16sp / 24sp
 * Medium = 14sp / 20sp
 * Small  = 12sp / 16sp
 *
 * Label:
 * Large  = 14sp / 20sp
 * Medium = 12sp / 16sp
 * Small  = 11sp / 16sp
 *
 * Format: FontSize / LineHeight
 */
