package com.etlikbilisim.cinescope.data.remote.dto.common

import com.google.gson.annotations.SerializedName

// ── Credits ─────────────────────────────────────────────────
data class CreditsResponse(
    val id: Int,
    val cast: List<CastDto>?,
    val crew: List<CrewDto>?
)

data class CastDto(
    val id: Int,
    val name: String?,
    val character: String?,
    @SerializedName("profile_path") val profilePath: String?,
    val order: Int?,
    @SerializedName("known_for_department") val knownForDepartment: String?
)

data class CrewDto(
    val id: Int,
    val name: String?,
    val job: String?,
    val department: String?,
    @SerializedName("profile_path") val profilePath: String?
)

// ── Videos ──────────────────────────────────────────────────
data class VideoResponse(
    val id: Int,
    val results: List<VideoDto>?
)

data class VideoDto(
    val id: String,
    val key: String?,
    val name: String?,
    val site: String?,
    val type: String?,
    val official: Boolean?
)

// ── Multi Search ────────────────────────────────────────────
data class MultiSearchResponse(
    val page: Int,
    val results: List<MultiSearchItemDto>,
    @SerializedName("total_pages") val totalPages: Int,
    @SerializedName("total_results") val totalResults: Int
)

data class MultiSearchItemDto(
    val id: Int,
    @SerializedName("media_type") val mediaType: String?, // "movie", "tv", "person"
    val title: String?,            // movie
    val name: String?,             // tv, person
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("profile_path") val profilePath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("first_air_date") val firstAirDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("known_for_department") val knownForDepartment: String?
)
