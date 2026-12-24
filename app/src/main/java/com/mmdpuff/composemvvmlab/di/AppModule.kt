package com.mmdpuff.composemvvmlab.di

import com.mmdpuff.composemvvmlab.api.ktor.ApiServies
import com.mmdpuff.composemvvmlab.viewmodel.catalog.HomeViewModel
import com.mmdpuff.composemvvmlab.viewmodel.manifest.ManifestViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApiServies(get()) }
    viewModel { HomeViewModel(get()) }
    viewModel { ManifestViewModel(get()) }
}
