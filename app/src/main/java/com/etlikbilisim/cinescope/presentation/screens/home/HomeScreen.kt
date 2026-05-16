package com.etlikbilisim.cinescope.presentation.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.etlikbilisim.cinescope.domain.model.Movie
import com.etlikbilisim.cinescope.domain.model.TvShow
import com.etlikbilisim.cinescope.presentation.components.*
import com.etlikbilisim.cinescope.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val popularMovies = viewModel.popularMovies.collectAsLazyPagingItems()
    val topRatedMovies = viewModel.topRatedMovies.collectAsLazyPagingItems()
    val nowPlayingMovies = viewModel.nowPlayingMovies.collectAsLazyPagingItems()
    val upcomingMovies = viewModel.upcomingMovies.collectAsLazyPagingItems()
    val popularTvShows = viewModel.popularTvShows.collectAsLazyPagingItems()
    val topRatedTvShows = viewModel.topRatedTvShows.collectAsLazyPagingItems()
    val onTheAirTvShows = viewModel.onTheAirTvShows.collectAsLazyPagingItems()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // App Title
        item {
            Text(
                text = "CineScope",
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // ── Movies ──────────────────────────────────────────
        item { SectionHeader(title = "🎬 Vizyondakiler") }
        item {
            MovieRow(
                movies = nowPlayingMovies,
                onMovieClick = { navController.navigate(Routes.movieDetail(it)) }
            )
        }

        item { SectionHeader(title = "🔥 Popüler Filmler") }
        item {
            MovieRow(
                movies = popularMovies,
                onMovieClick = { navController.navigate(Routes.movieDetail(it)) }
            )
        }

        item { SectionHeader(title = "⭐ En Çok Beğenilenler") }
        item {
            MovieRow(
                movies = topRatedMovies,
                onMovieClick = { navController.navigate(Routes.movieDetail(it)) }
            )
        }

        item { SectionHeader(title = "🎥 Yakında Gelecekler") }
        item {
            MovieRow(
                movies = upcomingMovies,
                onMovieClick = { navController.navigate(Routes.movieDetail(it)) }
            )
        }

        // ── TV Shows ────────────────────────────────────────
        item {
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
            )
        }

        item { SectionHeader(title = "📺 Popüler Diziler") }
        item {
            TvRow(
                tvShows = popularTvShows,
                onTvClick = { navController.navigate(Routes.tvDetail(it)) }
            )
        }

        item { SectionHeader(title = "⭐ En Beğenilen Diziler") }
        item {
            TvRow(
                tvShows = topRatedTvShows,
                onTvClick = { navController.navigate(Routes.tvDetail(it)) }
            )
        }

        item { SectionHeader(title = "📡 Yayındakiler") }
        item {
            TvRow(
                tvShows = onTheAirTvShows,
                onTvClick = { navController.navigate(Routes.tvDetail(it)) }
            )
        }
    }
}

@Composable
private fun MovieRow(
    movies: LazyPagingItems<Movie>,
    onMovieClick: (Int) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies.itemCount) { index ->
            movies[index]?.let { movie ->
                PosterCard(
                    title = movie.title,
                    posterPath = movie.posterPath,
                    voteAverage = movie.voteAverage,
                    onClick = { onMovieClick(movie.id) }
                )
            }
        }

        // Loading indicator
        if (movies.loadState.append is LoadState.Loading) {
            item {
                Box(
                    modifier = Modifier
                        .width(140.dp)
                        .height(200.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp
                    )
                }
            }
        }
    }
}

@Composable
private fun TvRow(
    tvShows: LazyPagingItems<TvShow>,
    onTvClick: (Int) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tvShows.itemCount) { index ->
            tvShows[index]?.let { show ->
                PosterCard(
                    title = show.name,
                    posterPath = show.posterPath,
                    voteAverage = show.voteAverage,
                    onClick = { onTvClick(show.id) }
                )
            }
        }

        if (tvShows.loadState.append is LoadState.Loading) {
            item {
                Box(
                    modifier = Modifier
                        .width(140.dp)
                        .height(200.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp
                    )
                }
            }
        }
    }
}
