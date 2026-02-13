package com.sathish.moviesapp.domain.usecase

import androidx.paging.PagingData
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.repository.MovieRepo
import kotlinx.coroutines.flow.Flow

class GetMovieUseCase (
    private val repo: MovieRepo
){
    operator fun invoke() : Flow<PagingData<Movie>> {
       return repo.getMovies()
    }
}