package com.okuloj.baseandroid

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.okuloj.baseandroid.feature.home.LessonDetailRoute
import com.okuloj.baseandroid.feature.home.LessonListRoute
import com.okuloj.baseandroid.feature.home.LessonViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LESSON_LIST_DESTINATION
    ) {
        composable(route = LESSON_LIST_DESTINATION) { backStackEntry ->
            val viewModel = hiltViewModel<LessonViewModel>(backStackEntry)

            LessonListRoute(
                onLessonClick = { lessonId ->
                    navController.navigate("$LESSON_DETAIL_DESTINATION/$lessonId")
                },
                viewModel = viewModel
            )
        }

        composable(
            route = "$LESSON_DETAIL_DESTINATION/{lessonId}",
            arguments =
            listOf(
                navArgument("lessonId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val parentEntry = navController.getBackStackEntry(LESSON_LIST_DESTINATION)
            val viewModel = hiltViewModel<LessonViewModel>(parentEntry)

            LessonDetailRoute(
                lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 0,
                onBackClick = navController::popBackStack,
                viewModel = viewModel
            )
        }
    }
}

private const val LESSON_LIST_DESTINATION = "lessons"
private const val LESSON_DETAIL_DESTINATION = "lesson"
