package com.etlikbilisim.cinescope.data.repository

import com.etlikbilisim.cinescope.data.local.dao.FavoriteDao
import com.etlikbilisim.cinescope.data.local.entity.FavoriteEntity
import com.etlikbilisim.cinescope.domain.model.FavoriteItem
import com.etlikbilisim.cinescope.domain.model.MediaType
import com.etlikbilisim.cinescope.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteDao: FavoriteDao
) : FavoriteRepository {

    override fun getAllFavorites(): Flow<List<FavoriteItem>> =
        favoriteDao.getAllFavorites().map { list -> list.map { it.toDomain() } }

    override fun getFavoritesByType(mediaType: MediaType): Flow<List<FavoriteItem>> =
        favoriteDao.getFavoritesByType(mediaType.name).map { list -> list.map { it.toDomain() } }

    override fun isFavorite(id: Int, mediaType: MediaType): Flow<Boolean> =
        favoriteDao.isFavorite(id, mediaType.name)

    override suspend fun toggleFavorite(item: FavoriteItem) {
        val isFav = favoriteDao.isFavorite(item.id, item.mediaType.name).first()
        if (isFav) {
            favoriteDao.removeFavorite(item.id, item.mediaType.name)
        } else {
            favoriteDao.addFavorite(FavoriteEntity.fromDomain(item))
        }
    }
}
