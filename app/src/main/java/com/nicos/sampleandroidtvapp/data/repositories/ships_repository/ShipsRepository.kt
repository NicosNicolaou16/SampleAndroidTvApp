package com.nicos.sampleandroidtvapp.data.repositories.ships_repository

import com.nicos.sampleandroidtvapp.room_database.init_database.MyRoomDatabase
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import com.nicos.sampleandroidtvapp.domain.remote.galaxies_service.ShipService
import kotlinx.coroutines.flow.collect
import javax.inject.Inject

class ShipsRepository @Inject constructor(
    private var shipService: ShipService,
    private var myRoomDatabase: MyRoomDatabase
) {

    suspend fun fetchShipsData(): MutableList<GalaxiesModel> {
        val shipsList = shipService.getShips()
        saveShipDataIntoDatabase(shipsList)
        return shipsList
    }

    private suspend fun saveShipDataIntoDatabase(galaxiesModelList: MutableList<GalaxiesModel>) {
        GalaxiesModel.insertTheShips(galaxiesModelList, myRoomDatabase).collect()
    }

    suspend fun queryToGetAllShips(): MutableList<GalaxiesModel> {
        return myRoomDatabase.shipDao().getAllShips()
    }
}