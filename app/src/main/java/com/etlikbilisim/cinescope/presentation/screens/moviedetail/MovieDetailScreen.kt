package com.etlikbilisim.cinescope.presentation.screens.moviedetail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.etlikbilisim.cinescope.presentation.components.*
import com.etlikbilisim.cinescope.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(
    navController: NavController,
    viewModel: MovieDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavorite.collectAsStateWithLifecycle()
    val context = LocalContext.current

    when {
        uiState.isLoading -> LoadingScreen()
        uiState.error != null -> ErrorScreen(
            message = uiState.error!!,
            onRetry = viewModel::loadMovieDetail
        )
        uiState.movie != null -> {
            val movie = uiState.movie!!

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {},
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                            }
                        },
                        actions = {
                            IconButton(onClick = viewModel::toggleFavorite) {
                                Icon(
                                    if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Favori",
                                    tint = if (isFavorite) Color.Red else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )
                }
            ) { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(padding)
                ) {
                    // Backdrop + Poster
                    BackdropHeader(
                        backdropPath = movie.backdropPath,
                        posterPath = movie.posterPath
                    )

                    // Title & Info
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = movie.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        if (movie.tagline.isNotEmpty()) {
                            Text(
                                text = movie.tagline,
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Meta row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Rating
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFFFFD700)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = String.format("%.1f", movie.voteAverage),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = " (${movie.voteCount})",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Runtime
                            if (movie.runtime > 0) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.Schedule,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${movie.runtime} dk",
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            // Release date
                            if (movie.releaseDate.isNotEmpty()) {
                                Text(
                                    text = movie.releaseDate.take(4),
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Genres
                    if (movie.genres.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        GenreChips(movie.genres.map { it.name })
                    }

                    // Overview
                    if (movie.overview.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Konu",
                            modifier = Modifier.padding(horizontal = 16.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = movie.overview,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 22.sp
                        )
                    }

                    // Videos / Trailers
                    val trailers = uiState.videos.filter {
                        it.site.equals("YouTube", ignoreCase = true) &&
                                (it.type.equals("Trailer", ignoreCase = true) ||
                                        it.type.equals("Teaser", ignoreCase = true))
                    }
                    if (trailers.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        SectionHeader(title = "🎬 Fragmanlar")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(trailers) { video ->
                                Card(
                                    modifier = Modifier
                                        .width(200.dp)
                                        .clickable {
                                            video.youtubeUrl?.let { url ->
                                                context.startActivity(
                                                    Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                                )
                                            }
                                        },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Box {
                                        AsyncImage(
                                            model = video.youtubeThumbnail,
                                            contentDescription = video.name,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(112.dp),
                                            contentScale = ContentScale.Crop
                                        )
                                        Icon(
                                            Icons.Default.PlayCircle,
                                            contentDescription = "Oynat",
                                            modifier = Modifier
                                                .size(48.dp)
                                                .align(Alignment.Center),
                                            tint = Color.White.copy(alpha = 0.9f)
                                        )
                                    }
                                    Text(
                                        text = video.name,
                                        modifier = Modifier.padding(8.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 2
                                    )
                                }
                            }
                        }
                    }

                    // Cast
                    if (uiState.cast.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        SectionHeader(title = "🎭 Oyuncular")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.cast.take(20)) { cast ->
                                CastCard(
                                    name = cast.name,
                                    character = cast.character,
                                    profilePath = cast.profilePath,
                                    onClick = { navController.navigate(Routes.personDetail(cast.id)) }
                                )
                            }
                        }
                    }

                    // Director
                    val director = uiState.crew.find { it.job == "Director" }
                    if (director != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Yönetmen: ",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = director.name,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.clickable {
                                    navController.navigate(Routes.personDetail(director.id))
                                }
                            )
                        }
                    }

                    // Similar Movies
                    if (uiState.similarMovies.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        SectionHeader(title = "🎥 Benzer Filmler")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.similarMovies) { similar ->
                                PosterCard(
                                    title = similar.title,
                                    posterPath = similar.posterPath,
                                    voteAverage = similar.voteAverage,
                                    onClick = {
                                        navController.navigate(Routes.movieDetail(similar.id))
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}
