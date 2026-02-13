package com.sathish.moviesapp.data.movies

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.sathish.moviesapp.api.TMDBService
import com.sathish.moviesapp.data.mapper.toDomain
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.model.MovieDetails
import com.sathish.moviesapp.domain.repository.MovieRepo
import kotlinx.coroutines.flow.Flow



class MovieRepoImpl (
    private val apiService: TMDBService,
): MovieRepo {
    override fun getMovies(): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                MoviesPagingSource(apiService)
            }
        ).flow
    }

    override suspend fun getMoviesDetails(movieId: Int): MovieDetails {
        val respose = apiService.getMovieDetails(movieId)
        val body = respose.body() ?:throw Exception("Error")
        return body.toDomain()
    }

}