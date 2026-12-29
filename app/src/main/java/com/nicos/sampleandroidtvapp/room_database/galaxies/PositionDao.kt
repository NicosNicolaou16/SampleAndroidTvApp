package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Dao
import androidx.room.Query
import com.nicos.sampleandroidtvapp.room_database.init_database.BaseDao

@Dao
interface PositionDao: BaseDao<BlackHoleModel, MutableList<BlackHoleModel>> {

    @Query("SELECT * FROM positionmodel")
    suspend fun getPosition(): BlackHoleModel

    @Query("DELETE FROM BlackHoleModel")
    suspend fun deleteAll()
}