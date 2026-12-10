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
fun FavoritesScreen(
    favoriteBooks: List<Book>,
    onBookClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Buku Favorit",
            style = MaterialTheme.typography.headlineSmall
        )

        if (favoriteBooks.isEmpty()) {

            Text("Belum ada buku favorit. Tambahkan dari Katalog.")

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoriteBooks, key = { it.id }) { book ->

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

                            Text("Penulis: ${book.author}")

                            Button(
                                onClick = { onBookClick(book.id) }
                            ) {
                                Text("Detail")
                            }

                            OutlinedButton(
                                onClick = { onRemoveFavorite(book.id) }
                            ) {
                                Text("Hapus dari Favorit")
                            }
                        }
                    }
                }
            }
        }
    }
}