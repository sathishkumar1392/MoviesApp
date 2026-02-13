package com.sathish.moviesapp.feature.moviedetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sathish.moviesapp.domain.model.MovieDetails
import com.sathish.moviesapp.domain.repository.MovieRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MovieDetailsUiState(
    val isLoading: Boolean = false,
    val movie: MovieDetails? = null,
    val error: String? = null
)

class MovieDetailsVM(
    private val repository: MovieRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val movieId: Int = savedStateHandle["id"] ?: error("movie_ids is missing")

    private val _uiState = MutableStateFlow(MovieDetailsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadDetails()
    }

    private fun loadDetails() {
        viewModelScope.launch {
            _uiState.value = MovieDetailsUiState(isLoading = true)

            try {
                val movie = repository.getMoviesDetails(movieId)
                _uiState.value = MovieDetailsUiState(movie = movie)
            } catch (e: Exception) {
                _uiState.value = MovieDetailsUiState(error = e.message)
            }
        }
    }
}