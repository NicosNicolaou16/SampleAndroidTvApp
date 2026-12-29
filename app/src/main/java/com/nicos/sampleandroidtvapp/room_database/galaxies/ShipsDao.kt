package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Dao
import androidx.room.Query
import com.nicos.sampleandroidtvapp.room_database.init_database.BaseDao

@Dao
interface ShipsDao : BaseDao<GalaxiesModel, MutableList<GalaxiesModel>> {

    @Query("SELECT * FROM shipsmodel")
    suspend fun getAllShips(): MutableList<GalaxiesModel>

    @Query("SELECT * FROM shipsmodel WHERE ship_id=:id")
    suspend fun getShipById(id: String): GalaxiesModel?
}