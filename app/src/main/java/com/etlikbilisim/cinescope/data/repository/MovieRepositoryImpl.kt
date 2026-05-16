package com.etlikbilisim.cinescope.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.etlikbilisim.cinescope.data.remote.api.TmdbApi
import com.etlikbilisim.cinescope.data.remote.dto.toDomain
import com.etlikbilisim.cinescope.domain.model.*
import com.etlikbilisim.cinescope.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val api: TmdbApi
) : MovieRepository {

    override fun getPopularMovies(): Flow<PagingData<Movie>> = createPager { page ->
        api.getPopularMovies(page = page)
    }

    override fun getTopRatedMovies(): Flow<PagingData<Movie>> = createPager { page ->
        api.getTopRatedMovies(page = page)
    }

    override fun getNowPlayingMovies(): Flow<PagingData<Movie>> = createPager { page ->
        api.getNowPlayingMovies(page = page)
    }

    override fun getUpcomingMovies(): Flow<PagingData<Movie>> = createPager { page ->
        api.getUpcomingMovies(page = page)
    }

    override suspend fun getMovieDetail(movieId: Int): Result<MovieDetail> = runCatching {
        api.getMovieDetail(movieId).toDomain()
    }

    override suspend fun getMovieCredits(movieId: Int): Result<Pair<List<Cast>, List<Crew>>> = runCatching {
        val response = api.getMovieCredits(movieId)
        val cast = response.cast?.map { it.toDomain() } ?: emptyList()
        val crew = response.crew?.map { it.toDomain() } ?: emptyList()
        Pair(cast, crew)
    }

    override suspend fun getMovieVideos(movieId: Int): Result<List<Video>> = runCatching {
        api.getMovieVideos(movieId).results?.map { it.toDomain() } ?: emptyList()
    }

    override suspend fun getSimilarMovies(movieId: Int): Result<List<Movie>> = runCatching {
        api.getSimilarMovies(movieId).results.map { it.toDomain() }
    }

    private fun createPager(
        apiCall: suspend (Int) -> com.etlikbilisim.cinescope.data.remote.dto.movie.MovieListResponse
    ): Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { MoviePagingSource(apiCall) }
    ).flow

    private class MoviePagingSource(
        private val apiCall: suspend (Int) -> com.etlikbilisim.cinescope.data.remote.dto.movie.MovieListResponse
    ) : PagingSource<Int, Movie>() {

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
            val page = params.key ?: 1
            return try {
                val response = apiCall(page)
                LoadResult.Page(
                    data = response.results.map { it.toDomain() },
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page >= response.totalPages) null else page + 1
                )
            } catch (e: Exception) {
                LoadResult.Error(e)
            }
        }

        override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
            return state.anchorPosition?.let { position ->
                state.closestPageToPosition(position)?.prevKey?.plus(1)
                    ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
            }
        }
    }
}
