package com.mmdpuff.composemvvmlab.feature.details

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    id: String,
    vm: DetailsViewModel = koinViewModel()
) {
    val uiState by vm.uiState.collectAsState()

    LaunchedEffect(id) {
        vm.FetchDetails(id)
    }

    Column(modifier = modifier) {

        when {
            uiState.isloading -> {
                Text("Loading...")
            }

            uiState.error != null -> {
                Text(uiState.error.orEmpty())
            }

            uiState.details != null -> {
                val code = uiState.details
                    ?.examples
                    ?.firstOrNull()
                    ?.code

                Text(code ?: "No examples available")
            }

            else -> {
                Text("No data found")
            }
        }
    }
}
