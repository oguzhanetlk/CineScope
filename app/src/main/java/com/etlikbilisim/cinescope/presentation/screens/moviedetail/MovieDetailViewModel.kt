package com.etlikbilisim.cinescope.presentation.screens.moviedetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.etlikbilisim.cinescope.domain.model.*
import com.etlikbilisim.cinescope.domain.repository.FavoriteRepository
import com.etlikbilisim.cinescope.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MovieDetailUiState(
    val isLoading: Boolean = true,
    val movie: MovieDetail? = null,
    val cast: List<Cast> = emptyList(),
    val crew: List<Crew> = emptyList(),
    val videos: List<Video> = emptyList(),
    val similarMovies: List<Movie> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val movieRepository: MovieRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val movieId: Int = savedStateHandle["movieId"] ?: 0

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState: StateFlow<MovieDetailUiState> = _uiState.asStateFlow()

    val isFavorite: StateFlow<Boolean> = favoriteRepository
        .isFavorite(movieId, MediaType.MOVIE)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    init {
        loadMovieDetail()
    }

    fun loadMovieDetail() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val detailResult = movieRepository.getMovieDetail(movieId)
            val creditsResult = movieRepository.getMovieCredits(movieId)
            val videosResult = movieRepository.getMovieVideos(movieId)
            val similarResult = movieRepository.getSimilarMovies(movieId)

            detailResult.fold(
                onSuccess = { detail ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            movie = detail,
                            cast = creditsResult.getOrDefault(Pair(emptyList(), emptyList())).first,
                            crew = creditsResult.getOrDefault(Pair(emptyList(), emptyList())).second,
                            videos = videosResult.getOrDefault(emptyList()),
                            similarMovies = similarResult.getOrDefault(emptyList())
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(isLoading = false, error = error.message ?: "Bir hata oluştu")
                    }
                }
            )
        }
    }

    fun toggleFavorite() {
        val movie = _uiState.value.movie ?: return
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(
                FavoriteItem(
                    id = movie.id,
                    mediaType = MediaType.MOVIE,
                    title = movie.title,
                    posterPath = movie.posterPath,
                    voteAverage = movie.voteAverage,
                    releaseDate = movie.releaseDate
                )
            )
        }
    }
}
