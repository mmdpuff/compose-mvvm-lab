package io.github.kotlib.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.kotlib.ui.theme.KotlibTheme

@Composable
fun LibraryCard(
    modifier: Modifier = Modifier,
    title: String = "",
    author: String = "",
    description: String = "",
    platforms: List<String> = emptyList(),
    metaStar: String = "",
    metaVersion: String = "",
    onClick: () -> Unit = {}
) {
    Card(
        modifier
            .fillMaxWidth()
            .clickable(true, onClick = onClick), shape = MaterialTheme.shapes.medium,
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
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                author,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(
                description,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyLarge,
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(platforms) { platform ->
                    Text(
                        platform,
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(50.dp)) {
                if (metaStar.isNotBlank())
                    Text(
                        "★ $metaStar",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                if (metaStar.isNotBlank())
                    Text(
                        metaVersion,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium,
                    )
            }
        }
    }
}

@Composable
@Preview(name = "Light")
fun LibraryCardLightPreview() {
    KotlibTheme(darkTheme = false) {
        LibraryCard(
            title = "Ktor",
            author = "by JetBrains · Networking",
            description = "Connected apps, without the complexity. A multiplatform HTTP client.",
            platforms = listOf("Android", "iOS", "JVM", "Web"),
            metaStar = "12.9k",
            metaVersion = "v3.1.3 · Apache 2.0"
        )
    }
}

@Composable
@Preview(name = "Dark")
fun LibraryCardDarkPreview() {
    KotlibTheme(darkTheme = true) {
        LibraryCard(
            title = "Ktor",
            author = "by JetBrains · Networking",
            description = "Connected apps, without the complexity. A multiplatform HTTP client.",
            platforms = listOf("Android", "iOS", "JVM", "Web"),
            metaStar = "12.9k",
            metaVersion = "v3.1.3 · Apache 2.0"
        )
    }
}
