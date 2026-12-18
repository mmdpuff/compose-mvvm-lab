package com.mmdpuff.composemvvmlab.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mmdpuff.composemvvmlab.view.DetailsScreen
import com.mmdpuff.composemvvmlab.view.HomeScreen
import com.mmdpuff.composemvvmlab.view.SplashScreen


@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentDestination = backStackEntry?.destination

    Scaffold { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = SplashScreen,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable<SplashScreen> {
                SplashScreen(onContinue = {
                    navController.navigate(Home) {

                        popUpTo<SplashScreen> {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                })
            }

            composable<Home> {

                HomeScreen(Modifier.padding(innerPadding), onCardClick = { id ->

                    navController.navigate(
                        Details(id = id)
                    )

                })
            }

            composable<Details> { backStackEntry ->

                val details = backStackEntry.toRoute<Details>()

                DetailsScreen(
                    id = details.id
                )
            }


        }
    }
}