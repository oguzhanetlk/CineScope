package com.etlikbilisim.cinescope.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.etlikbilisim.cinescope.data.local.dao.FavoriteDao
import com.etlikbilisim.cinescope.data.local.entity.FavoriteEntity

@Database(
    entities = [FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CineScopeDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}
