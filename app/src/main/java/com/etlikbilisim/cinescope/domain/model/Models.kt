package com.etlikbilisim.cinescope.domain.model

// ── Movie ───────────────────────────────────────────────────
data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String,
    val voteAverage: Double,
    val voteCount: Int,
    val genreIds: List<Int> = emptyList()
)

data class MovieDetail(
    val id: Int,
    val title: String,
    val originalTitle: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String,
    val voteAverage: Double,
    val voteCount: Int,
    val runtime: Int,
    val budget: Long,
    val revenue: Long,
    val status: String,
    val tagline: String,
    val genres: List<Genre>,
    val imdbId: String?
)

// ── TV Show ─────────────────────────────────────────────────
data class TvShow(
    val id: Int,
    val name: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val firstAirDate: String,
    val voteAverage: Double,
    val voteCount: Int
)

data class TvDetail(
    val id: Int,
    val name: String,
    val originalName: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val firstAirDate: String,
    val lastAirDate: String,
    val voteAverage: Double,
    val voteCount: Int,
    val status: String,
    val tagline: String,
    val genres: List<Genre>,
    val numberOfSeasons: Int,
    val numberOfEpisodes: Int,
    val networks: List<String>,
    val creators: List<String>
)

// ── Person ──────────────────────────────────────────────────
data class Person(
    val id: Int,
    val name: String,
    val profilePath: String?,
    val knownForDepartment: String?
)

data class PersonDetail(
    val id: Int,
    val name: String,
    val biography: String,
    val birthday: String?,
    val deathday: String?,
    val placeOfBirth: String?,
    val profilePath: String?,
    val knownForDepartment: String,
    val alsoKnownAs: List<String>,
    val movieCredits: List<PersonMovieCredit> = emptyList()
)

data class PersonMovieCredit(
    val id: Int,
    val title: String,
    val character: String,
    val posterPath: String?,
    val releaseDate: String,
    val voteAverage: Double
)

// ── Common ──────────────────────────────────────────────────
data class Genre(
    val id: Int,
    val name: String
)

data class Cast(
    val id: Int,
    val name: String,
    val character: String,
    val profilePath: String?,
    val order: Int
)

data class Crew(
    val id: Int,
    val name: String,
    val job: String,
    val department: String,
    val profilePath: String?
)

data class Video(
    val id: String,
    val key: String,
    val name: String,
    val site: String,
    val type: String,
    val isOfficial: Boolean
) {
    val youtubeUrl: String?
        get() = if (site.equals("YouTube", ignoreCase = true)) {
            "https://www.youtube.com/watch?v=$key"
        } else null

    val youtubeThumbnail: String?
        get() = if (site.equals("YouTube", ignoreCase = true)) {
            "https://img.youtube.com/vi/$key/hqdefault.jpg"
        } else null
}

// ── Search ──────────────────────────────────────────────────
sealed class SearchResult {
    data class MovieResult(val movie: Movie) : SearchResult()
    data class TvResult(val tvShow: TvShow) : SearchResult()
    data class PersonResult(val person: Person) : SearchResult()
}

// ── Favorites ───────────────────────────────────────────────
enum class MediaType { MOVIE, TV }

data class FavoriteItem(
    val id: Int,
    val mediaType: MediaType,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val releaseDate: String,
    val addedAt: Long = System.currentTimeMillis()
)
