package io.github.kotlib.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.composemvvmlab.R
import io.github.kotlib.data.dto.VersionDto
import io.github.kotlib.ui.theme.KotlibTheme
@Composable
fun VersionsCard(
    versions: List<VersionDto>,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.dp, MaterialTheme.colorScheme.outline
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = stringResource(R.string.versions),
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = stringResource(R.string.release_history),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                items(versions) { version ->
                    Card(
                        modifier = Modifier,
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        border = BorderStroke(
                            1.dp, MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp).fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = version.version,
                                    style = MaterialTheme.typography.titleLarge,
                                )
                                Text(
                                    text = version.date,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = version.title,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
            Text(
                text = stringResource(R.string.github_releases_link),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
@Preview(name = "Light")
fun VersionsCardLightPreview() {
    KotlibTheme(darkTheme = false) {
        VersionsCard(
            listOf(
                VersionDto("3.1.3", "May 2025", "Stable · Latest release"),
                VersionDto("3.1.2", "April 2025", "Bug fixes and improvements"),
                VersionDto("3.1.1", "March 2025", "Engine stability updates"),
            )
        )
    }
}

@Composable
@Preview(name = "Dark")
fun VersionsCardDarkPreview() {
    KotlibTheme(darkTheme = true) {
        VersionsCard(
            listOf(
                VersionDto("3.1.3", "May 2025", "Stable · Latest release"),
                VersionDto("3.1.2", "April 2025", "Bug fixes and improvements"),
                VersionDto("3.1.1", "March 2025", "Engine stability updates"),
            )
        )
    }
}
