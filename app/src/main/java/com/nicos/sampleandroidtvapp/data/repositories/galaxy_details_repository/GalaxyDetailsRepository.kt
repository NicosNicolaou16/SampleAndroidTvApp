package com.nicos.sampleandroidtvapp.data.repositories.galaxy_details_repository

import com.nicos.sampleandroidtvapp.room_database.init_database.MyRoomDatabase
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import javax.inject.Inject

class GalaxyDetailsRepository @Inject constructor(
    private var myRoomDatabase: MyRoomDatabase
) {

    suspend fun queryGalaxyById(id: Long): GalaxiesModel? {
        return myRoomDatabase.galaxiesDao().getGalaxyById(id)
    }
}