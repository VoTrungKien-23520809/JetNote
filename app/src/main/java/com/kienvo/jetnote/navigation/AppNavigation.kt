package com.kienvo.jetnote.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.kienvo.jetnote.screen.AddEditNoteScreen
import com.kienvo.jetnote.screen.HomeScreen
import com.kienvo.jetnote.screen.NoteViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")

    object AddNote : Screen("add_edit_note_screen")

    object EditNote : Screen("add_edit_note_screen/{noteId}") {
        fun passNoteId(noteId: String): String = "add_edit_note_screen/$noteId"
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    noteViewModel: NoteViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                navController = navController,
                noteViewModel = noteViewModel
            )
        }

        composable(route = Screen.AddNote.route) {
            AddEditNoteScreen(
                navController = navController,
                noteViewModel = noteViewModel,
                noteId = null
            )
        }

        composable(
            route = Screen.EditNote.route,
            arguments = listOf(
                navArgument("noteId") { type = NavType.StringType }
            )
        ) { entry ->
            val noteId = entry.arguments?.getString("noteId")
            AddEditNoteScreen(
                navController = navController,
                noteViewModel = noteViewModel,
                noteId = noteId
            )
        }
    }
}
