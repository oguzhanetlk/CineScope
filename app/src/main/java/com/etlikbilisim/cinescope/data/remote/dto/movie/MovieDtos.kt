package com.etlikbilisim.cinescope.data.remote.dto.movie

import com.google.gson.annotations.SerializedName

data class MovieListResponse(
    val page: Int,
    val results: List<MovieDto>,
    @SerializedName("total_pages") val totalPages: Int,
    @SerializedName("total_results") val totalResults: Int
)

data class MovieDto(
    val id: Int,
    val title: String?,
    @SerializedName("original_title") val originalTitle: String?,
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("vote_count") val voteCount: Int?,
    val popularity: Double?,
    @SerializedName("genre_ids") val genreIds: List<Int>?,
    @SerializedName("adult") val adult: Boolean?
)

data class MovieDetailDto(
    val id: Int,
    val title: String?,
    @SerializedName("original_title") val originalTitle: String?,
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("vote_count") val voteCount: Int?,
    val runtime: Int?,
    val budget: Long?,
    val revenue: Long?,
    val status: String?,
    val tagline: String?,
    val genres: List<GenreDto>?,
    @SerializedName("production_companies") val productionCompanies: List<ProductionCompanyDto>?,
    @SerializedName("imdb_id") val imdbId: String?
)

data class GenreDto(
    val id: Int,
    val name: String?
)

data class ProductionCompanyDto(
    val id: Int,
    val name: String?,
    @SerializedName("logo_path") val logoPath: String?,
    @SerializedName("origin_country") val originCountry: String?
)
