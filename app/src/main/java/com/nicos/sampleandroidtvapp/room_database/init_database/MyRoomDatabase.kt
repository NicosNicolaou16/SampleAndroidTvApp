package com.nicos.sampleandroidtvapp.room_database.init_database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nicos.sampleandroidtvapp.room_database.galaxies.BlackHoleDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.BlackHoleModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxyAndBlackHoleDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxyAndPlanetsDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.PlanetsDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.PlanetsModel
import com.nicos.sampleandroidtvapp.room_database.type_converter.ConverterBlackHole
import com.nicos.sampleandroidtvapp.room_database.type_converter.ConverterPlanets
import javax.inject.Inject

@Database(
    entities = [GalaxiesModel::class, BlackHoleModel::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(
    ConverterBlackHole::class,
)
abstract class MyRoomDatabase : RoomDatabase() {
    abstract fun galaxiesDao(): GalaxiesDao
    abstract fun blackHoleDao(): BlackHoleDao
    abstract fun galaxyAndBlackHoleDao(): GalaxyAndBlackHoleDao

    @Inject
    internal lateinit var myRoomDatabase: MyRoomDatabase

    companion object {
        internal const val DB_NAME = "DB_NAME"
    }

    fun deleteAll() {
        myRoomDatabase.clearAllTables()
    }
}