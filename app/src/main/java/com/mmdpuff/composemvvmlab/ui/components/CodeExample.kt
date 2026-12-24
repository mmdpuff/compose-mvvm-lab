package io.github.kotlib.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.mmdpuff.composemvvmlab.R
import io.github.kotlib.ui.theme.KotlibTheme
import io.github.kotlib.ui.theme.extendedTypography

@Composable
fun CodeExample(
    description: String,
    code: String,
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.code_example_title),
    metadata: String = ""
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
                title,
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                description,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Box(
                Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)

                    .background(MaterialTheme.colorScheme.background)
                    .border(
                        width = 1.dp, color =
                            MaterialTheme.colorScheme.outline, shape = MaterialTheme.shapes.medium
                    )
                    .padding(20.dp)
            ) {
                Text(
                    code,
                    style = MaterialTheme.extendedTypography.codeMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            Button(
                onClick = {},
                modifier = Modifier.height(48.dp),
                shape = MaterialTheme.shapes.small,
                border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(stringResource(R.string.copy_example))
            }
            if (metadata.isNotBlank()) {
                Text(
                    metadata,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
@Preview(name = "Light")
fun CodeExampleLightPreview() {
    KotlibTheme(darkTheme = false) {
        CodeExample(
            description = "A request, in just a few lines.",
            code = "val client = HttpClient {\n" +
                    "  install(ContentNegotiation) {\n" +
                    "    json()\n" +
                    "  }\n" +
                    "}\n" +
                    "\n" +
                    "val response = client.get(\n" +
                    "  \"https://api.example.com/libraries\"\n" +
                    ")"
        )
    }
}

@Composable
@Preview(name = "Dark")
fun CodeExampleDarkPreview() {
    KotlibTheme(darkTheme = true) {
        CodeExample(
            description = "A request, in just a few lines.",
            code = "val client = HttpClient {\n" +
                    "  install(ContentNegotiation) {\n" +
                    "    json()\n" +
                    "  }\n" +
                    "}\n" +
                    "\n" +
                    "val response = client.get(\n" +
                    "  \"https://api.example.com/libraries\"\n" +
                    ")"
        )
    }
}
