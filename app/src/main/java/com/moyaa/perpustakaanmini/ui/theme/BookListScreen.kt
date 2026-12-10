package com.moyaa.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.moyaa.perpustakaanmini.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    searchQuery: String,
    favoriteIds: Set<String>,
    onQueryChange: (String) -> Unit,
    onBookClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onlyAvailable: Boolean,
    onOnlyAvailableChange: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Katalog Buku",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange,
            label = { Text("Cari judul atau penulis") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row {
            Checkbox(
                checked = onlyAvailable,
                onCheckedChange = onOnlyAvailableChange
            )
            Text("Hanya tersedia", modifier = Modifier.padding(top = 12.dp))
        }

        Text("${books.size} buku ditemukan")

        if (books.isEmpty()) {
            Text("Tidak ada buku yang sesuai pencarian.")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(books, key = { it.id }) { book ->
                CatalogBookCard(
                    book = book,
                    isFavorite = favoriteIds.contains(book.id),
                    onDetail = { onBookClick(book.id) },
                    onFavorite = { onToggleFavorite(book.id) }
                )
            }
        }
    }
}

@Composable
private fun CatalogBookCard(
    book: Book,
    isFavorite: Boolean,
    onDetail: () -> Unit,
    onFavorite: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text("${book.author} • ${book.category}")
            Text("Stok: ${book.stock}")

            Button(onClick = onDetail) {
                Text("Lihat Detail")
            }

            Button(onClick = onFavorite) {
                Text(
                    if (isFavorite) "Hapus Favorit"
                    else "Tambah Favorit"
                )
            }
        }
    }
}