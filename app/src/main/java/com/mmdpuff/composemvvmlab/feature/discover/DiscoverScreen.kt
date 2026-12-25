package com.mmdpuff.composemvvmlab.feature.discover

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.mmdpuff.composemvvmlab.R
import com.mmdpuff.composemvvmlab.core.ui.components.AppLottie
import com.mmdpuff.composemvvmlab.core.ui.theme.kotlibCard
import io.github.kotlib.ui.components.LibraryCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun DiscoverScreen(
    modifier: Modifier = Modifier,
    onCardClick: (String) -> Unit,
    viewModel: DiscoverViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()




    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Less searching.\nMore building.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 45.sp
                )
                Text(
                    "Your next Kotlin & Compose\n" +
                            "building block is here.",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Box(
                    modifier
                        .kotlibCard()
                        .padding(16.dp, 12.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "")
                        Text(
                            "Find your next library", fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

        }
        item {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "In the spotlight",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    "01 / CURATED",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.primary
                )
            }

        }
        item {
            Box(
                Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.small)

                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF33294D),
                                Color(0xFF1A1C26)
                            ),
                            start = Offset(0f, 0f),
                            end = Offset(Float.POSITIVE_INFINITY, 0f)
                        )
                    )
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                        shape = MaterialTheme.shapes.small
                    )
            ) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(
                        "THE COMPOSE COLLECTION",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xffA78BFA),

                        )
                    Text(
                        "One UI.\n" +
                                "Every platform.",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xffF7F8FC),
                        lineHeight = 40.sp

                    )
                    Text(
                        "12 handpicked libraries for your\n" +
                                "next shared experience.",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xffA2A5B8)
                    )
                    Text(
                        "Explore collection ↗",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xffA78BFA)
                    )
                }

            }

        }
        item {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Community favorites",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    "View all →",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        when {
            uiState.isLoading -> {
                item {
                    AppLottie(
                        source = LottieCompositionSpec.RawRes(R.raw.loading)
                    )
                }
            }

            uiState.error != null -> {
                item {
                    Text(uiState.error.orEmpty())
                }
            }

            uiState.catalog != null -> {
                uiState.catalog?.libraries?.take(2)?.let { libraries ->
                    items(libraries) { library ->
                        LibraryCard(
                            title = library.name,
                            description = library.summary?.en ?: "",
                            author = library.publisher,
                            platforms = library.platforms,
                            metaVersion = library.license,
                            metaStar = library.stars.toString(),
                            onClick = {
                                onCardClick(library.id)
                            }
                        )
                    }
                }
            }
        }
    }
}
