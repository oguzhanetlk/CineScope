package com.etlikbilisim.cinescope.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.etlikbilisim.cinescope.domain.model.FavoriteItem
import com.etlikbilisim.cinescope.domain.model.MediaType

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: Int,
    val mediaType: String, // "MOVIE" or "TV"
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val releaseDate: String,
    val addedAt: Long = System.currentTimeMillis()
) {
    fun toDomain() = FavoriteItem(
        id = id,
        mediaType = MediaType.valueOf(mediaType),
        title = title,
        posterPath = posterPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        addedAt = addedAt
    )

    companion object {
        fun fromDomain(item: FavoriteItem) = FavoriteEntity(
            id = item.id,
            mediaType = item.mediaType.name,
            title = item.title,
            posterPath = item.posterPath,
            voteAverage = item.voteAverage,
            releaseDate = item.releaseDate,
            addedAt = item.addedAt
        )
    }
}
