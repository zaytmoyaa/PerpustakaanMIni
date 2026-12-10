package com.moyaa.perpustakaanmini.viewmodel

import com.moyaa.perpustakaanmini.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val matchesQuery = listOf(book.title, book.author)
                .any { it.contains(searchQuery, ignoreCase = true) }
            val matchesStock = !onlyAvailable || book.stock > 0
            matchesQuery && matchesStock
        }

    val favoriteBooks: List<Book>
        get() = books.filter { favoriteIds.contains(it.id) }
}
