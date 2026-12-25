package com.mmdpuff.composemvvmlab.core.navigation

import kotlinx.serialization.Serializable


@Serializable
data object SplashScreen


@Serializable
data object Home


@Serializable
data class DetailsRoute(val id: String)
