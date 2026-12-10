package com.moyaa.perpustakaanmini.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavType
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

import com.moyaa.perpustakaanmini.ui.theme.BookDetailScreen
import com.moyaa.perpustakaanmini.ui.theme.BookListScreen
import com.moyaa.perpustakaanmini.ui.theme.FavoritesScreen
import com.moyaa.perpustakaanmini.ui.theme.HomeScreen
import com.moyaa.perpustakaanmini.viewmodel.LibraryViewModel

private const val HOME = "home"
private const val CATALOG = "catalog"
private const val FAVORITES = "favorites"
private const val DETAIL = "detail/{bookId}"

private enum class MainTab(
    val route: String,
    val label: String,
    val marker: String
) {
    BERANDA(HOME, "Beranda", "B"),
    KATALOG(CATALOG, "Katalog", "K"),
    FAVORIT(FAVORITES, "Favorit", "F")
}

@Composable
fun LibraryApp(
    libraryViewModel: LibraryViewModel = viewModel()
) {
    val state by libraryViewModel.uiState
        .collectAsStateWithLifecycle()

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val mainTabs = MainTab.values()

    fun navigateToTab(route: String) {

        navController.navigate(route) {

            popUpTo(
                navController.graph.findStartDestination().id
            ) {
                saveState = true
            }

            launchSingleTop = true
            restoreState = true
        }
    }

    fun openBookDetail(bookId: String) {
        navController.navigate("detail/$bookId")
    }

    Scaffold(
        bottomBar = {

            if (mainTabs.any { tab -> tab.route == currentRoute }) {

                NavigationBar {

                    mainTabs.forEach { tab ->

                        NavigationBarItem(
                            selected = tab.route == currentRoute,

                            onClick = {
                                navigateToTab(tab.route)
                            },

                            icon = {
                                Text(tab.marker)
                            },

                            label = {
                                Text(tab.label)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            // Halaman Beranda

            composable(HOME) {

                HomeScreen(
                    totalBooks = state.books.size,
                    totalFavorites = state.favoriteBooks.size,

                    onOpenCatalog = {
                        navigateToTab(CATALOG)
                    },

                    onOpenFavorites = {
                        navigateToTab(FAVORITES)
                    }
                )
            }

            // Halaman Katalog

            composable(CATALOG) {

                BookListScreen(
                    books = state.visibleBooks,
                    searchQuery = state.searchQuery,
                    favoriteIds = state.favoriteIds,

                    onQueryChange = { query ->
                        libraryViewModel.updateSearchQuery(query)
                    },

                    onBookClick = { bookId ->
                        openBookDetail(bookId)
                    },

                    onToggleFavorite = { bookId ->
                        libraryViewModel.toggleFavorite(bookId)
                    },

                    onlyAvailable = state.onlyAvailable,
                    onOnlyAvailableChange = { enabled ->
                        libraryViewModel.updateOnlyAvailable(enabled)
                    }
                )
            }

            // Halaman Favorit

            composable(FAVORITES) {

                FavoritesScreen(
                    favoriteBooks = state.favoriteBooks,

                    onBookClick = { bookId ->
                        openBookDetail(bookId)
                    },

                    onRemoveFavorite = { bookId ->
                        libraryViewModel.toggleFavorite(bookId)
                    }
                )
            }

            // Halaman Detail Buku

            composable(
                route = DETAIL,
                arguments = listOf(
                    navArgument("bookId") {
                        type = NavType.StringType
                    }
                )
            ) { entry ->

                val bookId = entry.arguments
                    ?.getString("bookId")

                val selectedBook = state.books.find {
                    it.id == bookId
                }

                BookDetailScreen(
                    book = selectedBook,

                    isFavorite = state.favoriteIds.contains(bookId),

                    onBack = {
                        navController.popBackStack()
                    },

                    onToggleFavorite = { id ->
                        libraryViewModel.toggleFavorite(id)
                    }
                )
            }
        }
    }
}