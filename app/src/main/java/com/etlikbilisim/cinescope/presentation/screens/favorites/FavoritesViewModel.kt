package com.etlikbilisim.cinescope.presentation.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.etlikbilisim.cinescope.domain.model.FavoriteItem
import com.etlikbilisim.cinescope.domain.model.MediaType
import com.etlikbilisim.cinescope.domain.repository.FavoriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class FavoriteFilter { ALL, MOVIES, TV_SHOWS }

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val _filter = MutableStateFlow(FavoriteFilter.ALL)
    val filter: StateFlow<FavoriteFilter> = _filter.asStateFlow()

    val favorites: StateFlow<List<FavoriteItem>> = _filter
        .flatMapLatest { filter ->
            when (filter) {
                FavoriteFilter.ALL -> favoriteRepository.getAllFavorites()
                FavoriteFilter.MOVIES -> favoriteRepository.getFavoritesByType(MediaType.MOVIE)
                FavoriteFilter.TV_SHOWS -> favoriteRepository.getFavoritesByType(MediaType.TV)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setFilter(filter: FavoriteFilter) {
        _filter.value = filter
    }

    fun removeFavorite(item: FavoriteItem) {
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(item)
        }
    }
}
