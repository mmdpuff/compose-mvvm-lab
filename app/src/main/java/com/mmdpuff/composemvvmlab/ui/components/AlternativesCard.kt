package io.github.kotlib.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.composemvvmlab.R
import io.github.kotlib.data.dto.LibDto
import io.github.kotlib.ui.theme.KotlibTheme

@Composable
fun AlternativesCard(
    libs: List<LibDto>,
    modifier: Modifier = Modifier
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = stringResource(R.string.alternatives),
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = stringResource(R.string.alternatives_description),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                items(libs) { lib ->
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
                            modifier = Modifier
                                .padding(20.dp)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.lib_link, lib.name),
                                style = MaterialTheme.typography.titleLarge,
                            )
                            Text(
                                text = lib.desc,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview(name = "Light")
fun AlternativesCardLightPreview() {
    KotlibTheme(darkTheme = false) {
        AlternativesCard(
            listOf(
                LibDto("Ktorfit", "Retrofit-inspired, KSP-powered HTTP client for KMP."),
                LibDto("OkHttp", "Efficient HTTP client for Android and JVM."),
                LibDto("http4k", "Functional HTTP toolkit for Kotlin on the JVM."),
            )
        )
    }
}

@Composable
@Preview(name = "Dark")
fun AlternativesCardDarkPreview() {
    KotlibTheme(darkTheme = true) {
        AlternativesCard(
            listOf(
                LibDto("Ktorfit", "Retrofit-inspired, KSP-powered HTTP client for KMP."),
                LibDto("OkHttp", "Efficient HTTP client for Android and JVM."),
                LibDto("http4k", "Functional HTTP toolkit for Kotlin on the JVM."),
            )
        )
    }
}
