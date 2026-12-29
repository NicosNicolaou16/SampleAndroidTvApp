package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Dao
import androidx.room.Query
import com.nicos.sampleandroidtvapp.room_database.init_database.BaseDao

@Dao
interface BlackHoleDao : BaseDao<BlackHoleModel, MutableList<BlackHoleModel>> {

    @Query("SELECT * FROM BlackHoleModel WHERE galaxyId=:galaxyId")
    suspend fun getBlackHoleByGalaxyId(galaxyId: Long): BlackHoleModel?

    @Query("DELETE FROM BlackHoleModel")
    suspend fun deleteAll()
}