package com.sathish.moviesapp.feature.movielist

import androidx.paging.AsyncPagingDataDiffer
import androidx.paging.PagingData
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListUpdateCallback
import com.sathish.moviesapp.domain.model.Movie
import com.sathish.moviesapp.domain.model.MovieDetails
import com.sathish.moviesapp.domain.repository.MovieRepo
import com.sathish.moviesapp.domain.usecase.GetMovieUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class MovieListVMTest {

    private val dispatcher = StandardTestDispatcher()

   private val movieDiffCallback = object : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem == newItem
    }


   private class NoopListCallback : ListUpdateCallback {
        override fun onInserted(position: Int, count: Int) {}
        override fun onRemoved(position: Int, count: Int) {}
        override fun onMoved(fromPosition: Int, toPosition: Int) {}
        override fun onChanged(position: Int, count: Int, payload: Any?) {}
    }


    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `movies flow emits expected paging data`() = runTest {

        // Arrange
        val fakeMovies = listOf(
            Movie(1, "Movie 1", "Overview 1", null, "2024", 8.0),
            Movie(2, "Movie 2", "Overview 2", null, "2024", 7.5)
        )

        val fakeRepo = object : MovieRepo {

            override fun getMovies(): Flow<PagingData<Movie>> {
                return flowOf(PagingData.Companion.from(fakeMovies))
            }

            override suspend fun getMoviesDetails(movieId: Int): MovieDetails {
                throw NotImplementedError()
            }

        }

        val useCase = GetMovieUseCase(fakeRepo)
        val viewModel = MovieListVM(useCase)

        // Act
        val pagingData = viewModel.movies.first()

        val differ = AsyncPagingDataDiffer(
            diffCallback = movieDiffCallback,
            updateCallback = NoopListCallback(),
            workerDispatcher = dispatcher
        )

        differ.submitData(pagingData)
        advanceUntilIdle()

        // Assert
        assert(differ.snapshot().size == 2)
        assert(differ.snapshot()[0]?.title == "Movie 1")
    }

}