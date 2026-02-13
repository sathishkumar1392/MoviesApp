package com.sathish.moviesapp.di

import com.sathish.moviesapp.feature.moviedetails.MovieDetailsVM
import com.sathish.moviesapp.feature.movielist.MovieListVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


val viewModel = module {
     viewModelOf(::MovieListVM)
     viewModelOf(::MovieDetailsVM)
}