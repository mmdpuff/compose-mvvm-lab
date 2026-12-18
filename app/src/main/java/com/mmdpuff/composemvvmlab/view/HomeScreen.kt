package com.mmdpuff.composemvvmlab.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmdpuff.composemvvmlab.viewmodel.catalog.HomeViewModel
import com.mmdpuff.composemvvmlab.viewmodel.details.DetailsViewModel

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onCardClick: (String) -> Unit) {
    val vm: HomeViewModel = viewModel()
    val uiState by vm.uiState.collectAsState()

    val detailsVm: DetailsViewModel = viewModel()

    val detailsUiState by detailsVm.uiState.collectAsState()
    Column(modifier) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.error != null -> {
                Text(uiState.error ?: "")

            }

            uiState.catalog != null -> {
                LazyColumn {
                    items(uiState.catalog!!.libraries) {
                        Box(
                            Modifier
                                .padding(10.dp)
                                .fillMaxWidth()
                                .height(200.dp)
                                .background(Color.Red)
                                .padding(2.dp)
                                .clickable(
                                    true, onClick = {
                                        onCardClick(it.id)

                                    }
                                )

                        ) {
                            Column(Modifier.fillMaxSize()) {
                                Text(it.name)
                                Text(it.publisher)
                                Text(it.summary.en)

                            }
                        }

                    }
                }


            }
        }
    }
}























