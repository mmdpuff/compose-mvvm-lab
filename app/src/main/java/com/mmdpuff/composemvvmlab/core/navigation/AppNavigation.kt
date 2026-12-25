package com.mmdpuff.composemvvmlab.core.navigation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mmdpuff.composemvvmlab.R
import com.mmdpuff.composemvvmlab.core.ui.theme.AppTheme
import com.mmdpuff.composemvvmlab.feature.details.DetailsScreen
import com.mmdpuff.composemvvmlab.feature.discover.DiscoverScreen
import com.mmdpuff.composemvvmlab.feature.splash.SplashScreen
import io.github.kotlib.ui.theme.KotlibTheme

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val showTopBar = currentDestination?.route != SplashScreen::class.qualifiedName
    var themeMode by rememberSaveable {
        mutableStateOf(AppTheme.SYSTEM)
    }

    val darkTheme = when (themeMode) {
        AppTheme.SYSTEM -> isSystemInDarkTheme()
        AppTheme.LIGHT -> false
        AppTheme.DARK -> true
    }
    KotlibTheme(darkTheme) {
        Scaffold(
            topBar = {
                if (showTopBar) {
                    TopAppBar(
                        title = { Text("Kotlib") },
                        navigationIcon = {
                            Icon(
                                modifier = Modifier
                                    .padding(10.dp)
                                    .width(25.dp),
                                painter = painterResource(R.drawable.appicons),
                                contentDescription = ""
                            )
                        },
                        actions = {
                            TextButton(onClick = {
                                if (darkTheme) themeMode = AppTheme.LIGHT else themeMode =
                                    AppTheme.DARK
                            }) {
                                Text("Theme")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            }
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = SplashScreen,
                modifier = Modifier.padding(innerPadding)
            ) {

                composable<SplashScreen> {
                    SplashScreen(
                        onContinue = {
                            navController.navigate(Home) {
                                popUpTo<SplashScreen> {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }
                    )
                }

                composable<Home> {
                    DiscoverScreen(
                        onCardClick = { id ->
                            navController.navigate(DetailsRoute(id = id))
                        }
                    )
                }

                composable<DetailsRoute> { backStackEntry ->

                    val details = backStackEntry.toRoute<DetailsRoute>()

                    DetailsScreen(
                        id = details.id
                    )
                }
            }
        }
    }
}
