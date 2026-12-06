package com.mmdpuff.composemvvmlab.view

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmdpuff.composemvvmlab.viewmodel.CountriesViewmodel

@Composable
fun CountriesScreen(modifier: Modifier = Modifier) {
    val vm: CountriesViewmodel = viewModel()
    val countries by vm.countries.collectAsState()
    val loading by vm.lodaing.collectAsState()
    Scaffold { innerPadding ->
        if (!loading) {
            Text("LOADING...")
        } else {

            LazyColumn(Modifier.padding(innerPadding)) {
                items(countries) {
                    Text(it.name)
                }
            }
        }
    }
}