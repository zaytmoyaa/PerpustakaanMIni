package com.moyaa.perpustakaanmini.viewmodel

import com.moyaa.perpustakaanmini.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet()
) {

    val visibleBooks: List<Book>
        get() {
            return books.filter {
                it.title.contains(searchQuery, ignoreCase = true) ||
                        it.author.contains(searchQuery, ignoreCase = true)
            }
        }

    val favoriteBooks: List<Book>
        get() {
            return books.filter { book ->
                favoriteIds.contains(book.id)
            }
        }
}
