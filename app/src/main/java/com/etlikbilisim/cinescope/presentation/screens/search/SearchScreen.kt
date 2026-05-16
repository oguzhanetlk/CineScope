package com.etlikbilisim.cinescope.presentation.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.etlikbilisim.cinescope.domain.model.SearchResult
import com.etlikbilisim.cinescope.presentation.components.ImageUtil
import com.etlikbilisim.cinescope.presentation.components.SectionHeader
import com.etlikbilisim.cinescope.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val query by viewModel.query.collectAsState()
    val searchResults = viewModel.searchResults.collectAsLazyPagingItems()
    val trending = viewModel.trending.collectAsLazyPagingItems()

    val isSearching = query.length >= 2

    Column(modifier = Modifier.fillMaxSize()) {
        // Search Bar
        OutlinedTextField(
            value = query,
            onValueChange = viewModel::onQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Film, dizi veya kişi ara...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = viewModel::clearQuery) {
                        Icon(Icons.Default.Close, contentDescription = "Temizle")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
            )
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            if (isSearching) {
                // Search results
                items(searchResults.itemCount) { index ->
                    searchResults[index]?.let { result ->
                        SearchResultItem(
                            result = result,
                            onClick = {
                                when (result) {
                                    is SearchResult.MovieResult ->
                                        navController.navigate(Routes.movieDetail(result.movie.id))
                                    is SearchResult.TvResult ->
                                        navController.navigate(Routes.tvDetail(result.tvShow.id))
                                    is SearchResult.PersonResult ->
                                        navController.navigate(Routes.personDetail(result.person.id))
                                }
                            }
                        )
                    }
                }

                if (searchResults.itemCount == 0) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Sonuç bulunamadı",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                // Trending
                item { SectionHeader(title = "🔥 Trend Olanlar") }
                items(trending.itemCount) { index ->
                    trending[index]?.let { result ->
                        SearchResultItem(
                            result = result,
                            onClick = {
                                when (result) {
                                    is SearchResult.MovieResult ->
                                        navController.navigate(Routes.movieDetail(result.movie.id))
                                    is SearchResult.TvResult ->
                                        navController.navigate(Routes.tvDetail(result.tvShow.id))
                                    is SearchResult.PersonResult ->
                                        navController.navigate(Routes.personDetail(result.person.id))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResultItem(
    result: SearchResult,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail
        when (result) {
            is SearchResult.MovieResult -> {
                AsyncImage(
                    model = ImageUtil.posterUrl(result.movie.posterPath, "w92"),
                    contentDescription = result.movie.title,
                    modifier = Modifier
                        .width(60.dp)
                        .height(90.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            is SearchResult.TvResult -> {
                AsyncImage(
                    model = ImageUtil.posterUrl(result.tvShow.posterPath, "w92"),
                    contentDescription = result.tvShow.name,
                    modifier = Modifier
                        .width(60.dp)
                        .height(90.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            is SearchResult.PersonResult -> {
                AsyncImage(
                    model = ImageUtil.profileUrl(result.person.profilePath),
                    contentDescription = result.person.name,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = when (result) {
                    is SearchResult.MovieResult -> result.movie.title
                    is SearchResult.TvResult -> result.tvShow.name
                    is SearchResult.PersonResult -> result.person.name
                },
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Type badge
                val (icon, label, badgeColor) = when (result) {
                    is SearchResult.MovieResult -> Triple(Icons.Default.Movie, "Film", Color(0xFF1E88E5))
                    is SearchResult.TvResult -> Triple(Icons.Default.Tv, "Dizi", Color(0xFF43A047))
                    is SearchResult.PersonResult -> Triple(Icons.Default.Person, "Kişi", Color(0xFFFF8F00))
                }
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = badgeColor.copy(alpha = 0.15f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            icon,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = badgeColor
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = label,
                            fontSize = 11.sp,
                            color = badgeColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Rating for movie/tv
                when (result) {
                    is SearchResult.MovieResult -> {
                        if (result.movie.voteAverage > 0) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = Color(0xFFFFD700)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = String.format("%.1f", result.movie.voteAverage),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (result.movie.releaseDate.isNotEmpty()) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = result.movie.releaseDate.take(4),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    is SearchResult.TvResult -> {
                        if (result.tvShow.voteAverage > 0) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = Color(0xFFFFD700)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = String.format("%.1f", result.tvShow.voteAverage),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    is SearchResult.PersonResult -> {
                        result.person.knownForDepartment?.let { dept ->
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = dept,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Overview snippet for movie/tv
            when (result) {
                is SearchResult.MovieResult -> {
                    if (result.movie.overview.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = result.movie.overview,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                is SearchResult.TvResult -> {
                    if (result.tvShow.overview.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = result.tvShow.overview,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                else -> {}
            }
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
    )
}
