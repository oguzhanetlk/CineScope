package com.etlikbilisim.cinescope.presentation.screens.tvdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.etlikbilisim.cinescope.domain.model.*
import com.etlikbilisim.cinescope.domain.repository.FavoriteRepository
import com.etlikbilisim.cinescope.domain.repository.TvRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TvDetailUiState(
    val isLoading: Boolean = true,
    val tvShow: TvDetail? = null,
    val cast: List<Cast> = emptyList(),
    val crew: List<Crew> = emptyList(),
    val videos: List<Video> = emptyList(),
    val similarShows: List<TvShow> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class TvDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val tvRepository: TvRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val tvId: Int = savedStateHandle["tvId"] ?: 0

    private val _uiState = MutableStateFlow(TvDetailUiState())
    val uiState: StateFlow<TvDetailUiState> = _uiState.asStateFlow()

    val isFavorite: StateFlow<Boolean> = favoriteRepository
        .isFavorite(tvId, MediaType.TV)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    init {
        loadTvDetail()
    }

    fun loadTvDetail() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val detailResult = tvRepository.getTvDetail(tvId)
            val creditsResult = tvRepository.getTvCredits(tvId)
            val videosResult = tvRepository.getTvVideos(tvId)
            val similarResult = tvRepository.getSimilarTvShows(tvId)

            detailResult.fold(
                onSuccess = { detail ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            tvShow = detail,
                            cast = creditsResult.getOrDefault(Pair(emptyList(), emptyList())).first,
                            crew = creditsResult.getOrDefault(Pair(emptyList(), emptyList())).second,
                            videos = videosResult.getOrDefault(emptyList()),
                            similarShows = similarResult.getOrDefault(emptyList())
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
        val show = _uiState.value.tvShow ?: return
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(
                FavoriteItem(
                    id = show.id,
                    mediaType = MediaType.TV,
                    title = show.name,
                    posterPath = show.posterPath,
                    voteAverage = show.voteAverage,
                    releaseDate = show.firstAirDate
                )
            )
        }
    }
}
