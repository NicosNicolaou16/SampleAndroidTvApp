package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction

/**
 * One to One relationship Dao
 * */
@Dao
interface ShipAndPositionDao {

    @Transaction
    @Query("SELECT * FROM BlackHoleModel")
    fun getShipAndPosition(): MutableList<GalaxyAndBlackHoleModel>
}