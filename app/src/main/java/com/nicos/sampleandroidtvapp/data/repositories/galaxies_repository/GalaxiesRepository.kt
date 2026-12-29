package com.nicos.sampleandroidtvapp.data.repositories.galaxies_repository

import com.nicos.sampleandroidtvapp.room_database.init_database.MyRoomDatabase
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import com.nicos.sampleandroidtvapp.domain.remote.galaxies_service.GalaxiesService
import kotlinx.coroutines.flow.collect
import javax.inject.Inject

class GalaxiesRepository @Inject constructor(
    private var galaxiesService: GalaxiesService,
    private var myRoomDatabase: MyRoomDatabase
) {

    suspend fun fetchGalaxiesData(): MutableList<GalaxiesModel> {
        val galaxiesList = galaxiesService.getGalaxies()
        saveGalaxyDataIntoDatabase(galaxiesList)
        return galaxiesList
    }

    private suspend fun saveGalaxyDataIntoDatabase(galaxiesModelList: MutableList<GalaxiesModel>) {
        GalaxiesModel.insertTheGalaxies(galaxiesModelList, myRoomDatabase).collect()
    }

    suspend fun queryToGetAllGalaxies(): MutableList<GalaxiesModel> {
        return myRoomDatabase.galaxiesDao().getAllGalaxies()
    }
}