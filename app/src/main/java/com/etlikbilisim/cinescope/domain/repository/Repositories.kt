package com.etlikbilisim.cinescope.domain.repository

import androidx.paging.PagingData
import com.etlikbilisim.cinescope.domain.model.*
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getPopularMovies(): Flow<PagingData<Movie>>
    fun getTopRatedMovies(): Flow<PagingData<Movie>>
    fun getNowPlayingMovies(): Flow<PagingData<Movie>>
    fun getUpcomingMovies(): Flow<PagingData<Movie>>
    suspend fun getMovieDetail(movieId: Int): Result<MovieDetail>
    suspend fun getMovieCredits(movieId: Int): Result<Pair<List<Cast>, List<Crew>>>
    suspend fun getMovieVideos(movieId: Int): Result<List<Video>>
    suspend fun getSimilarMovies(movieId: Int): Result<List<Movie>>
}

interface TvRepository {
    fun getPopularTvShows(): Flow<PagingData<TvShow>>
    fun getTopRatedTvShows(): Flow<PagingData<TvShow>>
    fun getOnTheAirTvShows(): Flow<PagingData<TvShow>>
    suspend fun getTvDetail(tvId: Int): Result<TvDetail>
    suspend fun getTvCredits(tvId: Int): Result<Pair<List<Cast>, List<Crew>>>
    suspend fun getTvVideos(tvId: Int): Result<List<Video>>
    suspend fun getSimilarTvShows(tvId: Int): Result<List<TvShow>>
}

interface PersonRepository {
    suspend fun getPersonDetail(personId: Int): Result<PersonDetail>
}

interface SearchRepository {
    fun multiSearch(query: String): Flow<PagingData<SearchResult>>
    fun getTrending(): Flow<PagingData<SearchResult>>
}

interface FavoriteRepository {
    fun getAllFavorites(): Flow<List<FavoriteItem>>
    fun getFavoritesByType(mediaType: MediaType): Flow<List<FavoriteItem>>
    fun isFavorite(id: Int, mediaType: MediaType): Flow<Boolean>
    suspend fun toggleFavorite(item: FavoriteItem)
}
