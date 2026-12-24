package com.mmdpuff.composemvvmlab.feature.details

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DetailsScreen(modifier: Modifier = Modifier, id: String, vm: DetailsViewModel = viewModel()) {

    val uiState by vm.uiState.collectAsState()
    LaunchedEffect(Unit) {
        vm.FetchDetails(id)
    }
    Column {
        Text(uiState.details?.examples[0]?.code ?: "")
    }
}
