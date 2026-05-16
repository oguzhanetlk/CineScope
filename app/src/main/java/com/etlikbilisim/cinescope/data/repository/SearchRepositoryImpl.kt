package com.etlikbilisim.cinescope.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.etlikbilisim.cinescope.data.remote.api.TmdbApi
import com.etlikbilisim.cinescope.data.remote.dto.common.MultiSearchResponse
import com.etlikbilisim.cinescope.data.remote.dto.toSearchResult
import com.etlikbilisim.cinescope.domain.model.SearchResult
import com.etlikbilisim.cinescope.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SearchRepositoryImpl @Inject constructor(
    private val api: TmdbApi
) : SearchRepository {

    override fun multiSearch(query: String): Flow<PagingData<SearchResult>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = {
            SearchPagingSource { page -> api.multiSearch(query = query, page = page) }
        }
    ).flow

    override fun getTrending(): Flow<PagingData<SearchResult>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = {
            SearchPagingSource { page -> api.getTrending(page = page) }
        }
    ).flow

    private class SearchPagingSource(
        private val apiCall: suspend (Int) -> MultiSearchResponse
    ) : PagingSource<Int, SearchResult>() {

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, SearchResult> {
            val page = params.key ?: 1
            return try {
                val response = apiCall(page)
                val results = response.results.mapNotNull { it.toSearchResult() }
                LoadResult.Page(
                    data = results,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page >= response.totalPages) null else page + 1
                )
            } catch (e: Exception) {
                LoadResult.Error(e)
            }
        }

        override fun getRefreshKey(state: PagingState<Int, SearchResult>): Int? {
            return state.anchorPosition?.let { position ->
                state.closestPageToPosition(position)?.prevKey?.plus(1)
                    ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
            }
        }
    }
}
