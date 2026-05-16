package com.etlikbilisim.cinescope.data.remote.dto.person

import com.google.gson.annotations.SerializedName

data class PersonDetailDto(
    val id: Int,
    val name: String?,
    val biography: String?,
    val birthday: String?,
    val deathday: String?,
    @SerializedName("place_of_birth") val placeOfBirth: String?,
    @SerializedName("profile_path") val profilePath: String?,
    @SerializedName("known_for_department") val knownForDepartment: String?,
    val popularity: Double?,
    @SerializedName("also_known_as") val alsoKnownAs: List<String>?
)

data class PersonMovieCreditsResponse(
    val id: Int,
    val cast: List<PersonCastDto>?
)

data class PersonCastDto(
    val id: Int,
    val title: String?,
    val character: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?
)
