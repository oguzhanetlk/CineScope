package com.etlikbilisim.cinescope.data.remote.api

import com.etlikbilisim.cinescope.data.remote.dto.common.CreditsResponse
import com.etlikbilisim.cinescope.data.remote.dto.common.VideoResponse
import com.etlikbilisim.cinescope.data.remote.dto.movie.MovieDetailDto
import com.etlikbilisim.cinescope.data.remote.dto.movie.MovieListResponse
import com.etlikbilisim.cinescope.data.remote.dto.person.PersonDetailDto
import com.etlikbilisim.cinescope.data.remote.dto.person.PersonMovieCreditsResponse
import com.etlikbilisim.cinescope.data.remote.dto.tv.TvDetailDto
import com.etlikbilisim.cinescope.data.remote.dto.tv.TvListResponse
import com.etlikbilisim.cinescope.data.remote.dto.common.MultiSearchResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {

    // ── Movies ──────────────────────────────────────────────
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MovieListResponse

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MovieListResponse

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MovieListResponse

    @GET("movie/upcoming")
    suspend fun getUpcomingMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MovieListResponse

    @GET("movie/{movie_id}")
    suspend fun getMovieDetail(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "tr-TR"
    ): MovieDetailDto

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "tr-TR"
    ): CreditsResponse

    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "tr-TR"
    ): VideoResponse

    @GET("movie/{movie_id}/similar")
    suspend fun getSimilarMovies(
        @Path("movie_id") movieId: Int,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MovieListResponse

    // ── TV Shows ────────────────────────────────────────────
    @GET("tv/popular")
    suspend fun getPopularTvShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): TvListResponse

    @GET("tv/top_rated")
    suspend fun getTopRatedTvShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): TvListResponse

    @GET("tv/on_the_air")
    suspend fun getOnTheAirTvShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): TvListResponse

    @GET("tv/{tv_id}")
    suspend fun getTvDetail(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "tr-TR"
    ): TvDetailDto

    @GET("tv/{tv_id}/credits")
    suspend fun getTvCredits(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "tr-TR"
    ): CreditsResponse

    @GET("tv/{tv_id}/videos")
    suspend fun getTvVideos(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "tr-TR"
    ): VideoResponse

    @GET("tv/{tv_id}/similar")
    suspend fun getSimilarTvShows(
        @Path("tv_id") tvId: Int,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): TvListResponse

    // ── People ──────────────────────────────────────────────
    @GET("person/{person_id}")
    suspend fun getPersonDetail(
        @Path("person_id") personId: Int,
        @Query("language") language: String = "tr-TR"
    ): PersonDetailDto

    @GET("person/{person_id}/movie_credits")
    suspend fun getPersonMovieCredits(
        @Path("person_id") personId: Int,
        @Query("language") language: String = "tr-TR"
    ): PersonMovieCreditsResponse

    // ── Search ──────────────────────────────────────────────
    @GET("search/multi")
    suspend fun multiSearch(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MultiSearchResponse

    // ── Trending ─────────────────────────────────────────────
    @GET("trending/all/{time_window}")
    suspend fun getTrending(
        @Path("time_window") timeWindow: String = "week",
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): MultiSearchResponse
}
