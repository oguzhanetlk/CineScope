package com.etlikbilisim.cinescope.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.etlikbilisim.cinescope.data.remote.api.TmdbApi
import com.etlikbilisim.cinescope.data.remote.dto.toDomain
import com.etlikbilisim.cinescope.domain.model.*
import com.etlikbilisim.cinescope.domain.repository.TvRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TvRepositoryImpl @Inject constructor(
    private val api: TmdbApi
) : TvRepository {

    override fun getPopularTvShows(): Flow<PagingData<TvShow>> = createPager { page ->
        api.getPopularTvShows(page = page)
    }

    override fun getTopRatedTvShows(): Flow<PagingData<TvShow>> = createPager { page ->
        api.getTopRatedTvShows(page = page)
    }

    override fun getOnTheAirTvShows(): Flow<PagingData<TvShow>> = createPager { page ->
        api.getOnTheAirTvShows(page = page)
    }

    override suspend fun getTvDetail(tvId: Int): Result<TvDetail> = runCatching {
        api.getTvDetail(tvId).toDomain()
    }

    override suspend fun getTvCredits(tvId: Int): Result<Pair<List<Cast>, List<Crew>>> = runCatching {
        val response = api.getTvCredits(tvId)
        val cast = response.cast?.map { it.toDomain() } ?: emptyList()
        val crew = response.crew?.map { it.toDomain() } ?: emptyList()
        Pair(cast, crew)
    }

    override suspend fun getTvVideos(tvId: Int): Result<List<Video>> = runCatching {
        api.getTvVideos(tvId).results?.map { it.toDomain() } ?: emptyList()
    }

    override suspend fun getSimilarTvShows(tvId: Int): Result<List<TvShow>> = runCatching {
        api.getSimilarTvShows(tvId).results.map { it.toDomain() }
    }

    private fun createPager(
        apiCall: suspend (Int) -> com.etlikbilisim.cinescope.data.remote.dto.tv.TvListResponse
    ): Flow<PagingData<TvShow>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { TvPagingSource(apiCall) }
    ).flow

    private class TvPagingSource(
        private val apiCall: suspend (Int) -> com.etlikbilisim.cinescope.data.remote.dto.tv.TvListResponse
    ) : PagingSource<Int, TvShow>() {

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, TvShow> {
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

        override fun getRefreshKey(state: PagingState<Int, TvShow>): Int? {
            return state.anchorPosition?.let { position ->
                state.closestPageToPosition(position)?.prevKey?.plus(1)
                    ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
            }
        }
    }
}
