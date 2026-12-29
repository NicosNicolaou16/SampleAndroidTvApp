package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.*
import com.nicos.sampleandroidtvapp.room_database.init_database.MyRoomDatabase
import com.nicos.sampleandroidtvapp.room_database.type_converter.ConverterBlackHole
import com.nicos.sampleandroidtvapp.room_database.type_converter.ConverterPlanets
import kotlinx.coroutines.flow.flow

@Entity
data class GalaxiesModel(
    @PrimaryKey
    var id: Long,
    var name: String?,
    var type: String?,
    var image: String?,
    @TypeConverters(ConverterBlackHole::class)
    var black_hole: BlackHoleModel?,
    @TypeConverters(ConverterPlanets::class)
    var planets: MutableList<PlanetsModel>?,
) {

    constructor() : this(
        -1,
        null,
        null,
        null,
        null,
        null
    )

    companion object {
        suspend fun insertTheGalaxies(
            galaxiesModelList: MutableList<GalaxiesModel>,
            myRoomDatabase: MyRoomDatabase
        ) =
            flow {
                saveGalaxies(galaxiesModelList, myRoomDatabase).collect {
                    myRoomDatabase.galaxiesDao()
                        .insertOrReplaceList(it) //insert the galaxies
                }
                emit(
                    myRoomDatabase.galaxiesDao().getAllGalaxies()
                ) //return with flow - emit all galaxies data
            }

        private suspend fun saveGalaxies(
            galaxiesModelList: MutableList<GalaxiesModel>,
            myRoomDatabase: MyRoomDatabase
        ) =
            flow {
                val galaxiesModelListSaved = mutableListOf<GalaxiesModel>()
                //delete the old black holes and planets before saving the new ones
                myRoomDatabase.blackHoleDao().deleteAll()
                myRoomDatabase.planetsDao().deleteAll()
                galaxiesModelList.forEach { galaxy ->
                    saveBlackHole(galaxy, myRoomDatabase)
                    savePlanets(galaxy, myRoomDatabase)
                    galaxiesModelListSaved.add(galaxy) //add the galaxy data into list to insert into the database
                }
                emit(galaxiesModelListSaved)
            }

        /**
         * insert black hole object - one to one
         * */
        private suspend fun saveBlackHole(galaxy: GalaxiesModel, myRoomDatabase: MyRoomDatabase) {
            galaxy.black_hole?.let { blackHole ->
                blackHole.galaxyId = galaxy.id //link the black hole with the galaxy
                BlackHoleModel.insertTheBlackHole(blackHole, myRoomDatabase)
            }
        }

        /**
         * insert planets list - one to many
         * */
        private suspend fun savePlanets(galaxy: GalaxiesModel, myRoomDatabase: MyRoomDatabase) {
            galaxy.planets?.let { planets ->
                planets.forEach { it.galaxyId = galaxy.id } //link the planets with the galaxy
                PlanetsModel.insertThePlanets(planets, myRoomDatabase)
            }
        }
    }
}