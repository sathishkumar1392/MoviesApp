package com.sathish.moviesapp.domain.repository

import androidx.paging.PagingData
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.model.MovieDetails
import kotlinx.coroutines.flow.Flow

interface MovieRepo {
        fun getMovies():Flow<PagingData<Movie>>
        suspend fun getMoviesDetails(movieId: Int): MovieDetails
}