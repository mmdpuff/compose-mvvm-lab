package com.mmdpuff.composemvvmlab.navigation

import kotlinx.serialization.Serializable


@Serializable
data object SplashScreen


@Serializable
data object Home


@Serializable
data class Details(val id: String)