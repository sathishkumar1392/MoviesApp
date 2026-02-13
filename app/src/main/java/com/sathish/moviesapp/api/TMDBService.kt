package com.sathish.moviesapp.api

import com.sathish.moviesapp.data.movies.model.MovieDetailsResponseDTO
import com.sathish.moviesapp.data.movies.model.MovieResponseDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TMDBService  {
    @GET("/3/movie/now_playing")
    suspend fun getMoviesList(
        @Query("page") page: Int
    ): Response<MovieResponseDTO>

    @GET("/3/movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") id: Int
    ): Response<MovieDetailsResponseDTO>
}