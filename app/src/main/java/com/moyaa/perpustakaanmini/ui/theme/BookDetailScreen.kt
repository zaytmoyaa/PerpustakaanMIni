package com.moyaa.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.moyaa.perpustakaanmini.model.Book

@Composable
fun BookDetailScreen(
    book: Book?,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onBack) {
            Text("Kembali")
        }

        if (book == null) {
            Text("Buku tidak ditemukan")
            return@Column
        }

        Text(
            text = "Detail Buku",
            style = MaterialTheme.typography.headlineSmall
        )

        val details = listOf(
            "ID" to book.id,
            "Judul" to book.title,
            "Penulis" to book.author,
            "Kategori" to book.category,
            "Stok" to book.stock.toString()
        )

        details.forEach { (label, value) ->
            Text("$label: $value")
        }

        Button(
            onClick = { onToggleFavorite(book.id) }
        ) {
            Text(
                if (isFavorite) "Hapus Favorit"
                else "Tambahkan ke Favorit"
            )
        }
    }
}