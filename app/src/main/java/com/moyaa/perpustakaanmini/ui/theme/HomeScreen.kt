package com.moyaa.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    totalBooks: Int,
    totalFavorites: Int,
    onOpenCatalog: () -> Unit,
    onOpenFavorites: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Perpustakaan Mini",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(text = "Total koleksi: $totalBooks buku")

        Text(text = "Buku favorit: $totalFavorites")

        val menus = listOf(
            "Buka Katalog" to onOpenCatalog,
            "Lihat Favorit" to onOpenFavorites
        )

        menus.forEach { (label, action) ->
            Button(
                onClick = action,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(label)
            }
        }

        Text("Data belum tersimpan secara permanen.")
    }
}