package com.okuloj.baseandroid

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.okuloj.baseandroid.feature.home.LessonDetailRoute
import com.okuloj.baseandroid.feature.home.LessonListRoute

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LessonListDestination
    ) {
        composable(route = LessonListDestination) {
            LessonListRoute(
                onLessonClick = { lessonId ->
                    navController.navigate("$LessonDetailDestination/$lessonId")
                }
            )
        }

        composable(
            route = "$LessonDetailDestination/{lessonId}",
            arguments =
            listOf(
                navArgument("lessonId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            LessonDetailRoute(
                lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 0,
                onBackClick = navController::popBackStack
            )
        }
    }
}

private const val LessonListDestination = "lessons"
private const val LessonDetailDestination = "lesson"

