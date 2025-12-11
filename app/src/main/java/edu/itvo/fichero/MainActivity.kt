package edu.itvo.fichero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.itvo.fichero.data.local.DataStoreManager
import edu.itvo.fichero.data.repository.ContentRepositoryImpl
import edu.itvo.fichero.data.repository.UserRepositoryImpl
import edu.itvo.fichero.presentation.screens.HomeScreen
import edu.itvo.fichero.presentation.screens.ProfileScreen
import edu.itvo.fichero.presentation.screens.WordDetailScreen
import edu.itvo.fichero.presentation.screens.WordListScreen
import edu.itvo.fichero.presentation.viewmodel.MainViewModel
import edu.itvo.fichero.presentation.viewmodel.MainViewModelFactory
import edu.itvo.fichero.ui.theme.FicheroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dataStoreManager = DataStoreManager(this)
        val userRepository = UserRepositoryImpl(dataStoreManager)
        
        val db = androidx.room.Room.databaseBuilder(
            applicationContext,
            edu.itvo.fichero.data.local.FicheroDatabase::class.java, "fichero-database"
        ).build()
        
        val contentRepository = edu.itvo.fichero.data.repository.RoomContentRepository(db.themeDao(), db.wordDao())
        val viewModelFactory = MainViewModelFactory(userRepository, contentRepository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[MainViewModel::class.java]

        setContent {
            FicheroTheme {
                val navController = rememberNavController()
                val selectedTheme by viewModel.selectedTheme.collectAsState()
                val selectedWord by viewModel.selectedWord.collectAsState()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            viewModel = viewModel,
                            onThemeSelected = { theme ->
                                viewModel.selectTheme(theme)
                                navController.navigate("word_list")
                            },
                            onProfileClicked = {
                                navController.navigate("profile")
                            }
                        )
                    }
                    composable("word_list") {
                        selectedTheme?.let { theme ->
                            WordListScreen(
                                theme = theme,
                                viewModel = viewModel,
                                onWordSelected = { word ->
                                    viewModel.selectWord(word)
                                    navController.navigate("word_detail")
                                },
                                onBackClicked = {
                                    viewModel.clearSelection()
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                    composable("word_detail") {
                        selectedWord?.let { word ->
                            WordDetailScreen(
                                word = word,
                                onBackClicked = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                    composable("profile") {
                        ProfileScreen(
                            viewModel = viewModel,
                            onBackClicked = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}