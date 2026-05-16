package com.etlikbilisim.cinescope.data.remote.dto

import com.etlikbilisim.cinescope.data.remote.dto.common.*
import com.etlikbilisim.cinescope.data.remote.dto.movie.*
import com.etlikbilisim.cinescope.data.remote.dto.person.*
import com.etlikbilisim.cinescope.data.remote.dto.tv.*
import com.etlikbilisim.cinescope.domain.model.*

// ── Movie Mappers ───────────────────────────────────────────
fun MovieDto.toDomain() = Movie(
    id = id,
    title = title ?: originalTitle ?: "Bilinmeyen",
    overview = overview ?: "",
    posterPath = posterPath,
    backdropPath = backdropPath,
    releaseDate = releaseDate ?: "",
    voteAverage = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0,
    genreIds = genreIds ?: emptyList()
)

fun MovieDetailDto.toDomain() = MovieDetail(
    id = id,
    title = title ?: "Bilinmeyen",
    originalTitle = originalTitle ?: "",
    overview = overview ?: "",
    posterPath = posterPath,
    backdropPath = backdropPath,
    releaseDate = releaseDate ?: "",
    voteAverage = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0,
    runtime = runtime ?: 0,
    budget = budget ?: 0L,
    revenue = revenue ?: 0L,
    status = status ?: "",
    tagline = tagline ?: "",
    genres = genres?.map { Genre(it.id, it.name ?: "") } ?: emptyList(),
    imdbId = imdbId
)

// ── TV Mappers ──────────────────────────────────────────────
fun TvDto.toDomain() = TvShow(
    id = id,
    name = name ?: originalName ?: "Bilinmeyen",
    overview = overview ?: "",
    posterPath = posterPath,
    backdropPath = backdropPath,
    firstAirDate = firstAirDate ?: "",
    voteAverage = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0
)

fun TvDetailDto.toDomain() = TvDetail(
    id = id,
    name = name ?: "Bilinmeyen",
    originalName = originalName ?: "",
    overview = overview ?: "",
    posterPath = posterPath,
    backdropPath = backdropPath,
    firstAirDate = firstAirDate ?: "",
    lastAirDate = lastAirDate ?: "",
    voteAverage = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0,
    status = status ?: "",
    tagline = tagline ?: "",
    genres = genres?.map { Genre(it.id, it.name ?: "") } ?: emptyList(),
    numberOfSeasons = numberOfSeasons ?: 0,
    numberOfEpisodes = numberOfEpisodes ?: 0,
    networks = networks?.mapNotNull { it.name } ?: emptyList(),
    creators = createdBy?.mapNotNull { it.name } ?: emptyList()
)

// ── Person Mappers ──────────────────────────────────────────
fun PersonDetailDto.toDomain(credits: List<PersonMovieCredit> = emptyList()) = PersonDetail(
    id = id,
    name = name ?: "",
    biography = biography ?: "",
    birthday = birthday,
    deathday = deathday,
    placeOfBirth = placeOfBirth,
    profilePath = profilePath,
    knownForDepartment = knownForDepartment ?: "",
    alsoKnownAs = alsoKnownAs ?: emptyList(),
    movieCredits = credits
)

fun PersonCastDto.toDomain() = PersonMovieCredit(
    id = id,
    title = title ?: "",
    character = character ?: "",
    posterPath = posterPath,
    releaseDate = releaseDate ?: "",
    voteAverage = voteAverage ?: 0.0
)

// ── Common Mappers ──────────────────────────────────────────
fun CastDto.toDomain() = Cast(
    id = id,
    name = name ?: "",
    character = character ?: "",
    profilePath = profilePath,
    order = order ?: 0
)

fun CrewDto.toDomain() = Crew(
    id = id,
    name = name ?: "",
    job = job ?: "",
    department = department ?: "",
    profilePath = profilePath
)

fun VideoDto.toDomain() = Video(
    id = id,
    key = key ?: "",
    name = name ?: "",
    site = site ?: "",
    type = type ?: "",
    isOfficial = official ?: false
)

fun MultiSearchItemDto.toSearchResult(): SearchResult? {
    return when (mediaType) {
        "movie" -> SearchResult.MovieResult(
            Movie(
                id = id,
                title = title ?: name ?: "Bilinmeyen",
                overview = overview ?: "",
                posterPath = posterPath,
                backdropPath = backdropPath,
                releaseDate = releaseDate ?: "",
                voteAverage = voteAverage ?: 0.0,
                voteCount = 0
            )
        )
        "tv" -> SearchResult.TvResult(
            TvShow(
                id = id,
                name = name ?: title ?: "Bilinmeyen",
                overview = overview ?: "",
                posterPath = posterPath,
                backdropPath = backdropPath,
                firstAirDate = firstAirDate ?: "",
                voteAverage = voteAverage ?: 0.0,
                voteCount = 0
            )
        )
        "person" -> SearchResult.PersonResult(
            Person(
                id = id,
                name = name ?: "",
                profilePath = profilePath,
                knownForDepartment = knownForDepartment
            )
        )
        else -> null
    }
}
