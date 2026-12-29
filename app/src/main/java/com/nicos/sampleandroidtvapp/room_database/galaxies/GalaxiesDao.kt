package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Dao
import androidx.room.Query
import com.nicos.sampleandroidtvapp.room_database.init_database.BaseDao

@Dao
interface GalaxiesDao : BaseDao<GalaxiesModel, MutableList<GalaxiesModel>> {

    @Query("SELECT * FROM GalaxiesModel")
    suspend fun getAllGalaxies(): MutableList<GalaxiesModel>

    @Query("SELECT * FROM GalaxiesModel WHERE id=:id")
    suspend fun getGalaxyById(id: Long): GalaxiesModel?
}