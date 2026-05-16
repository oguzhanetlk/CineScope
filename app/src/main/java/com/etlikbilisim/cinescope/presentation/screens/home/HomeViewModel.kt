package com.etlikbilisim.cinescope.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.etlikbilisim.cinescope.domain.model.Movie
import com.etlikbilisim.cinescope.domain.model.TvShow
import com.etlikbilisim.cinescope.domain.repository.MovieRepository
import com.etlikbilisim.cinescope.domain.repository.TvRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    movieRepository: MovieRepository,
    tvRepository: TvRepository
) : ViewModel() {

    val popularMovies: Flow<PagingData<Movie>> =
        movieRepository.getPopularMovies().cachedIn(viewModelScope)

    val topRatedMovies: Flow<PagingData<Movie>> =
        movieRepository.getTopRatedMovies().cachedIn(viewModelScope)

    val nowPlayingMovies: Flow<PagingData<Movie>> =
        movieRepository.getNowPlayingMovies().cachedIn(viewModelScope)

    val upcomingMovies: Flow<PagingData<Movie>> =
        movieRepository.getUpcomingMovies().cachedIn(viewModelScope)

    val popularTvShows: Flow<PagingData<TvShow>> =
        tvRepository.getPopularTvShows().cachedIn(viewModelScope)

    val topRatedTvShows: Flow<PagingData<TvShow>> =
        tvRepository.getTopRatedTvShows().cachedIn(viewModelScope)

    val onTheAirTvShows: Flow<PagingData<TvShow>> =
        tvRepository.getOnTheAirTvShows().cachedIn(viewModelScope)
}
