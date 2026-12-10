package com.moyaa.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import com.moyaa.perpustakaanmini.data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibraryViewModel : ViewModel() {

    private val repository = BookRepository()

    private val _uiState = MutableStateFlow(
        LibraryUiState(books = repository.getAllBooks())
    )

    val uiState: StateFlow<LibraryUiState> =
        _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(searchQuery = query)
        }
    }

    fun updateOnlyAvailable(enabled: Boolean) {
        _uiState.update { current ->
            current.copy(onlyAvailable = enabled)
        }
    }

    fun toggleFavorite(bookId: String) {
        _uiState.update { state ->

            val favorites = state.favoriteIds.toMutableSet()

            if (!favorites.add(bookId)) {
                favorites.remove(bookId)
            }

            state.copy(favoriteIds = favorites.toSet())
        }
    }
}