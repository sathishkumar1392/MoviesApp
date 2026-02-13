package com.sathish.moviesapp.data.mapper

import com.sathish.moviesapp.data.movies.model.Result
import com.sathish.moviesapp.domain.model.Movie

fun Result.toDomain(): Movie {
    return Movie(
        id = this.id,
        title = this.title,
        overview = this.overview,
        posterPath = this.poster_path,
        releaseDate = this.release_date,
        rating = this.vote_average
    )
}