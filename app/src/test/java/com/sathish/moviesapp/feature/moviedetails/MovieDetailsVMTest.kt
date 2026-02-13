package com.sathish.moviesapp.feature.moviedetails

import androidx.lifecycle.SavedStateHandle
import androidx.paging.PagingData
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.model.MovieDetails
import com.sathish.moviesapp.domain.repository.MovieRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MovieDetailsVMTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadDetails emits success`() = runTest {
        val fakeRepo = object : MovieRepo {

            override fun getMovies(): Flow<PagingData<Movie>> {
                return emptyFlow()
            }

            override suspend fun getMoviesDetails(movieId: Int): MovieDetails {
                return MovieDetails(
                    id = 1,
                    title = "Test",
                    overview = "Test Overview",
                    posterPath = "/gbVwHl4YPSq6BcC92TQpe7qUTh6.jpg",
                    releaseDate = "2024",
                    rating = 8.0
                )
            }
        }

        val vm = MovieDetailsVM(
            fakeRepo,
            SavedStateHandle(mapOf("id" to 1))
        )

        advanceUntilIdle()

        assert(vm.uiState.value.movie?.title == "Test")
    }
}