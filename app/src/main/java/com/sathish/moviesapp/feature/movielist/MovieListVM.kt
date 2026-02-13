package com.sathish.moviesapp.feature.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.usecase.GetMovieUseCase
import kotlinx.coroutines.flow.Flow

class MovieListVM(
     getMovieUseCase: GetMovieUseCase
): ViewModel() {

    val movies: Flow<PagingData<Movie>> =
        getMovieUseCase()
            .cachedIn(viewModelScope)

}