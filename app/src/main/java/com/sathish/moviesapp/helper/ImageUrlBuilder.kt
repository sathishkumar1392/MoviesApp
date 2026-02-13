package com.sathish.moviesapp.helper


object ImageUrlBuilder {
    private const val BASE_URL = "https://image.tmdb.org/t/p/"

    fun buildImageUrl(path: String?, size: String = "w500"): String? {
        return path?.let { "$BASE_URL$size$it" }
    }
}