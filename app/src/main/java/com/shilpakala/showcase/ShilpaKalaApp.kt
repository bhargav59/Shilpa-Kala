package com.shilpakala.showcase

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.shilpakala.showcase.navigation.DetailRoute
import com.shilpakala.showcase.navigation.HeritageRoute
import com.shilpakala.showcase.navigation.HomeRoute
import com.shilpakala.showcase.navigation.TimelineRoute
import com.shilpakala.showcase.ui.screens.DetailScreen
import com.shilpakala.showcase.ui.screens.HeritageScreen
import com.shilpakala.showcase.ui.screens.HomeScreen
import com.shilpakala.showcase.ui.screens.TimelineScreen
import com.shilpakala.showcase.ui.theme.ShilpaKalaTheme

/**
 * Root composable for the Shilpa-Kala Showcase app.
 * Sets up theming and navigation graph with animated transitions.
 */
@Composable
fun ShilpaKalaApp() {
    ShilpaKalaTheme(darkTheme = true) {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            enterTransition = {
                fadeIn(animationSpec = tween(300)) + slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                fadeOut(animationSpec = tween(300))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(300))
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(300)) + slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                    animationSpec = tween(300)
                )
            }
        ) {
            // Home — Gallery Grid
            composable<HomeRoute> {
                HomeScreen(
                    onSculptureClick = { sculptureId ->
                        navController.navigate(DetailRoute(sculptureId))
                    },
                    onHeritageClick = {
                        navController.navigate(HeritageRoute)
                    }
                )
            }

            // Detail — Full sculpture view
            composable<DetailRoute> { backStackEntry ->
                val route = backStackEntry.toRoute<DetailRoute>()
                DetailScreen(
                    sculptureId = route.sculptureId,
                    onBack = { navController.popBackStack() },
                    onViewTimeline = { sculptureId ->
                        navController.navigate(TimelineRoute(sculptureId))
                    }
                )
            }

            // Timeline — Creation journey
            composable<TimelineRoute> { backStackEntry ->
                val route = backStackEntry.toRoute<TimelineRoute>()
                TimelineScreen(
                    sculptureId = route.sculptureId,
                    onBack = { navController.popBackStack() }
                )
            }

            // Heritage — Carving styles history
            composable<HeritageRoute> {
                HeritageScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
