package com.sathish.moviesapp.data.mapper

import com.sathish.moviesapp.data.movies.model.MovieDetailsResponseDTO
import com.sathish.moviesapp.domain.model.MovieDetails

fun MovieDetailsResponseDTO.toDomain(): MovieDetails {
    return MovieDetails(
        id = this.id,
        title = this.title,
        overview = this.overview,
        posterPath = this.poster_path,
        releaseDate = this.release_date,
        rating = this.vote_average
    )
}