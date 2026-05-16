package com.etlikbilisim.cinescope.data.remote.dto.tv

import com.etlikbilisim.cinescope.data.remote.dto.movie.GenreDto
import com.google.gson.annotations.SerializedName

data class TvListResponse(
    val page: Int,
    val results: List<TvDto>,
    @SerializedName("total_pages") val totalPages: Int,
    @SerializedName("total_results") val totalResults: Int
)

data class TvDto(
    val id: Int,
    val name: String?,
    @SerializedName("original_name") val originalName: String?,
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("first_air_date") val firstAirDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("vote_count") val voteCount: Int?,
    val popularity: Double?,
    @SerializedName("genre_ids") val genreIds: List<Int>?
)

data class TvDetailDto(
    val id: Int,
    val name: String?,
    @SerializedName("original_name") val originalName: String?,
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("first_air_date") val firstAirDate: String?,
    @SerializedName("last_air_date") val lastAirDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("vote_count") val voteCount: Int?,
    val status: String?,
    val tagline: String?,
    val genres: List<GenreDto>?,
    @SerializedName("number_of_seasons") val numberOfSeasons: Int?,
    @SerializedName("number_of_episodes") val numberOfEpisodes: Int?,
    @SerializedName("episode_run_time") val episodeRunTime: List<Int>?,
    val networks: List<NetworkDto>?,
    @SerializedName("created_by") val createdBy: List<CreatorDto>?
)

data class NetworkDto(
    val id: Int,
    val name: String?,
    @SerializedName("logo_path") val logoPath: String?
)

data class CreatorDto(
    val id: Int,
    val name: String?,
    @SerializedName("profile_path") val profilePath: String?
)
