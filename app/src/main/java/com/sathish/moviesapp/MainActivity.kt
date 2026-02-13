package com.sathish.moviesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sathish.moviesapp.MainActivity.AppDestination.MOVIE_DETAILS
import com.sathish.moviesapp.feature.moviedetails.MovieDetailsScreen
import com.sathish.moviesapp.feature.movielist.MovieListScreen
import com.sathish.moviesapp.ui.theme.MoviesAppTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {

     object AppDestination {
        const val MOVIE_LIST = "MovieList"
        const val MOVIE_DETAILS = "MovieDetailed/{id}"
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAppTheme {
               AppNavHost()
            }
        }
    }
}


@Composable
private fun AppNavHost() {
    val startDestination = MainActivity.AppDestination.MOVIE_LIST
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = startDestination) {
            MovieListScreen(
                viewModel = koinViewModel(),
                onSelectedMovieItem = {
                    navController.navigate(MOVIE_DETAILS.replace("{id}", it.toString()))
                }
            )
        }

        composable(route = MOVIE_DETAILS,
            arguments = listOf(
                navArgument("id") { type = androidx.navigation.NavType.IntType }
            )) {
            MovieDetailsScreen(
                viewModel = koinViewModel(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}


