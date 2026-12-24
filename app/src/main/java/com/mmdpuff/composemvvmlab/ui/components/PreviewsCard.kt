package io.github.kotlib.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.kotlib.ui.theme.KotlibTheme
import io.github.kotlib.ui.theme.extendedTypography
import com.mmdpuff.composemvvmlab.R

@Composable
fun PreviewCard(
    modifier: Modifier = Modifier,
    code: String = "",
    description: String = "",
    metadata: String = "",
    previewTitle: String = "",
    previewSubtitle: String = ""
) {
    Card(
        modifier
            .fillMaxWidth(), shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ), border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                stringResource(R.string.previews),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (description.isNotBlank()) {
                Text(
                    text = description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.background,
                        shape = MaterialTheme.shapes.medium
                    )
                    .border(
                        width = 1.dp, color =
                            MaterialTheme.colorScheme.outline, shape = MaterialTheme.shapes.medium
                    )
                    .padding(20.dp)
            ) {
                Column(
                    Modifier.fillMaxWidth().padding(5.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (previewTitle.isNotBlank()) {
                        Text(
                            text = previewTitle,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (previewSubtitle.isNotBlank()) {
                        Text(
                            text = previewSubtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .background(MaterialTheme.colorScheme.background)
                            .border(
                                width = 1.dp,
                                color =
                                    MaterialTheme.colorScheme.outline,
                                shape = MaterialTheme.shapes.medium
                            )
                            .padding(20.dp)
                    ) {
                        Text(
                            code,
                            style = MaterialTheme.extendedTypography.codeMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
            if (metadata.isNotBlank()) {
                Text(
                    stringResource(R.string.headless_library),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    metadata,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

        }
    }
}

@Composable
@Preview(name = "Light")
fun PreviewCardLightPreview() {
    KotlibTheme(darkTheme = false) {
        PreviewCard(
            description = "From request to response.",
            previewTitle = "GET  /libraries",
            previewSubtitle = "200 OK  ·  124ms",
            code = """
                {
                  "name": "Ktor",
                  "platforms": ["android", "ios", "web"],
                  "multiplatform": true
                }
            """.trimIndent(),
            metadata = "Ktor is a networking toolkit, so there is no visual UI preview. Try the example request to see it in action."
        )
    }
}

@Composable
@Preview(name = "Dark")
fun PreviewCardDarkPreview() {
    KotlibTheme(darkTheme = true) {
        PreviewCard(
            description = "From request to response.",
            previewTitle = "GET  /libraries",
            previewSubtitle = "200 OK  ·  124ms",
            code = """
                {
                  "name": "Ktor",
                  "platforms": ["android", "ios", "web"],
                  "multiplatform": true
                }
            """.trimIndent(),
            metadata = "Ktor is a networking toolkit, so there is no visual UI preview. Try the example request to see it in action."
        )
    }
}
