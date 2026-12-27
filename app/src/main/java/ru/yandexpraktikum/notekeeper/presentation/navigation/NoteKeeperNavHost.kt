package ru.yandexpraktikum.notekeeper.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.yandexpraktikum.add_note.presentation.AddNoteScreen
import ru.yandexpraktikum.add_note.presentation.AddNoteViewModel
import ru.yandexpraktikum.all_notes.presentation.AllNotesScreen
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModel
import ru.yandexpraktikum.notekeeper.di.AppComponent

@Composable
fun NoteKeeperNavHost(
    appComponent: AppComponent,
    navController: NavHostController
) {
    val componentProvider = remember(appComponent) {
        appComponent.componentProvider()
    }
    NavHost(
        navController = navController,
        startDestination = Screen.AllNotes.route
    ) {
        composable(route = Screen.AllNotes.route) {
            val component = remember(componentProvider) {
                componentProvider.initAllNotesComponent()
            }

            DisposableEffect(componentProvider) {
                onDispose {
                    componentProvider.clearAllNotesComponent()
                }
            }

            val vm: AllNotesViewModel = viewModel(
                factory = component.getAllNotesViewModelFactory()
            )

            AllNotesScreen(
                viewModel = vm,
                onAddNoteClick = {
                    navController.navigate(Screen.AddNote.route)
                }
            )
        }
        composable(route = Screen.AddNote.route) {
            val component = remember(componentProvider) {
                componentProvider.initAddNoteComponent()
            }

            DisposableEffect(componentProvider) {
                onDispose {
                    componentProvider.clearAddNoteComponent()
                }
            }

            val vm: AddNoteViewModel = viewModel(
                factory = component.getAddNoteViewModelFactory()
            )

            AddNoteScreen(
                viewModel = vm,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}