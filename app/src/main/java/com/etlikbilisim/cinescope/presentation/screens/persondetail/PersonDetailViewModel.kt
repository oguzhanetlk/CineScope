package com.etlikbilisim.cinescope.presentation.screens.persondetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.etlikbilisim.cinescope.domain.model.PersonDetail
import com.etlikbilisim.cinescope.domain.repository.PersonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PersonDetailUiState(
    val isLoading: Boolean = true,
    val person: PersonDetail? = null,
    val error: String? = null
)

@HiltViewModel
class PersonDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val personRepository: PersonRepository
) : ViewModel() {

    private val personId: Int = savedStateHandle["personId"] ?: 0

    private val _uiState = MutableStateFlow(PersonDetailUiState())
    val uiState: StateFlow<PersonDetailUiState> = _uiState.asStateFlow()

    init {
        loadPersonDetail()
    }

    fun loadPersonDetail() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            personRepository.getPersonDetail(personId).fold(
                onSuccess = { detail ->
                    _uiState.update { it.copy(isLoading = false, person = detail) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(isLoading = false, error = error.message ?: "Bir hata oluştu")
                    }
                }
            )
        }
    }
}
