package com.etlikbilisim.cinescope.presentation.screens.tvdetail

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
fun TvDetailScreen(
    navController: NavController,
    viewModel: TvDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavorite.collectAsStateWithLifecycle()
    val context = LocalContext.current

    when {
        uiState.isLoading -> LoadingScreen()
        uiState.error != null -> ErrorScreen(
            message = uiState.error!!,
            onRetry = viewModel::loadTvDetail
        )
        uiState.tvShow != null -> {
            val show = uiState.tvShow!!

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
                        backdropPath = show.backdropPath,
                        posterPath = show.posterPath
                    )

                    // Title & Info
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = show.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        if (show.tagline.isNotEmpty()) {
                            Text(
                                text = show.tagline,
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
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFFFFD700)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = String.format("%.1f", show.voteAverage),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = " (${show.voteCount})",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Seasons
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Tv,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${show.numberOfSeasons} Sezon",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Episodes
                            Text(
                                text = "${show.numberOfEpisodes} Bölüm",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Status
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val statusText = when (show.status) {
                                "Returning Series" -> "Devam Ediyor"
                                "Ended" -> "Sona Erdi"
                                "Canceled" -> "İptal Edildi"
                                "In Production" -> "Yapım Aşamasında"
                                else -> show.status
                            }
                            val statusColor = when (show.status) {
                                "Returning Series" -> Color(0xFF43A047)
                                "Ended" -> Color(0xFFE53935)
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = statusColor.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = statusText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = statusColor
                                )
                            }

                            // Air dates
                            if (show.firstAirDate.isNotEmpty()) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "${show.firstAirDate.take(4)} - ${
                                        if (show.status == "Ended") show.lastAirDate.take(4) else "..."
                                    }",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Networks & Creators
                        if (show.networks.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Yayıncı: ${show.networks.joinToString(", ")}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (show.creators.isNotEmpty()) {
                            Text(
                                text = "Yaratıcı: ${show.creators.joinToString(", ")}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Genres
                    if (show.genres.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        GenreChips(show.genres.map { it.name })
                    }

                    // Overview
                    if (show.overview.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Konu",
                            modifier = Modifier.padding(horizontal = 16.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = show.overview,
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

                    // Similar Shows
                    if (uiState.similarShows.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        SectionHeader(title = "📺 Benzer Diziler")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.similarShows) { similar ->
                                PosterCard(
                                    title = similar.name,
                                    posterPath = similar.posterPath,
                                    voteAverage = similar.voteAverage,
                                    onClick = {
                                        navController.navigate(Routes.tvDetail(similar.id))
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
