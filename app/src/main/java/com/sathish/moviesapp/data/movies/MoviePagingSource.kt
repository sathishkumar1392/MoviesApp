package com.sathish.moviesapp.data.movies

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.sathish.moviesapp.api.TMDBService
import com.sathish.moviesapp.data.mapper.toDomain
import com.sathish.moviesapp.domain.model.Movie

class MoviesPagingSource(
    private val apiService: TMDBService
) : PagingSource<Int, Movie>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {

        val page = params.key ?: 1
        Log.d("Paging", "Loading page: $page")
        return try {
            val response = apiService.getMoviesList(page)

            if (!response.isSuccessful) {
                return LoadResult.Error(Exception(response.message()))
            }

            val body = response.body()
                ?: return LoadResult.Error(Exception("Body is null"))

            val movies = body.results.map { it.toDomain() }

            LoadResult.Page(
                data = movies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (page < body.total_pages) page + 1 else null
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition
    }
}