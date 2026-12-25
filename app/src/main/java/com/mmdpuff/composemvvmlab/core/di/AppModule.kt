package com.mmdpuff.composemvvmlab.core.di

import com.mmdpuff.composemvvmlab.core.network.ApiServies
import com.mmdpuff.composemvvmlab.feature.details.DetailsViewModel
import com.mmdpuff.composemvvmlab.feature.discover.DiscoverViewModel
import com.mmdpuff.composemvvmlab.feature.splash.ManifestViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApiServies(get()) }
    viewModel { DiscoverViewModel(get()) }
    viewModel { ManifestViewModel(get()) }
    viewModel { DetailsViewModel(get()) }
}
