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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.composemvvmlab.R
import io.github.kotlib.ui.theme.extendedTypography
import io.github.kotlib.ui.theme.KotlibTheme

@Composable
fun VersionCatalog(
    modifier: Modifier = Modifier,
    libsVersionsToml: String = "",
    gradleBuildCode: String = "",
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
                stringResource(R.string.version_catalog),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = stringResource(R.string.libs_versions),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
                Text(
                    libsVersionsToml,
                    style = MaterialTheme.extendedTypography.codeMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            Text(
                text = stringResource(R.string.build_gradle),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
                Text(
                    gradleBuildCode,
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
                Text(stringResource(R.string.copy))
            }
        }
    }
}

@Composable
@Preview(name = "Light")
fun VersionCatalogLightPreview() {
    KotlibTheme(darkTheme = false) {
        VersionCatalog(
            libsVersionsToml = """
                [versions]
                ktor = "3.1.3"

                [libraries]
                ktor-client-core = {
                  module = "io.ktor:ktor-client-core",
                  version.ref = "ktor"
                }
            """.trimIndent(),

            gradleBuildCode = """
                    commonMain.dependencies {
                      implementation(libs.ktor.client.core)
                    }
                """.trimIndent()
        )
    }
}

@Composable
@Preview(name = "Dark")
fun VersionCatalogDarkPreview() {
    KotlibTheme(darkTheme = true) {
        VersionCatalog(
            libsVersionsToml = """
                [versions]
                ktor = "3.1.3"

                [libraries]
                ktor-client-core = {
                  module = "io.ktor:ktor-client-core",
                  version.ref = "ktor"
                }
            """.trimIndent(),

            gradleBuildCode = """
                commonMain.dependencies {
                  implementation(libs.ktor.client.core)
                }
                """.trimIndent()
        )
    }
}
