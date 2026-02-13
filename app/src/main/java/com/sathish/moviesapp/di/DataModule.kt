package com.sathish.moviesapp.di


import com.sathish.moviesapp.data.movies.MovieRepoImpl
import com.sathish.moviesapp.domain.repository.MovieRepo
import com.sathish.moviesapp.domain.usecase.GetMovieUseCase
import org.koin.dsl.module

val dataModule = module {
    single<MovieRepo> {
        MovieRepoImpl(
            apiService = get()
        )
    }

    factory {
        GetMovieUseCase(
            repo = get()
        )
    }
}

