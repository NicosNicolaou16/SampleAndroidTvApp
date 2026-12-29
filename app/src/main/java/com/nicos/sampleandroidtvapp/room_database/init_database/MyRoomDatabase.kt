package com.nicos.sampleandroidtvapp.room_database.init_database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nicos.sampleandroidtvapp.room_database.type_converter.ConverterPosition
import com.nicos.sampleandroidtvapp.room_database.galaxies.PositionDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.BlackHoleModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesDao
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import javax.inject.Inject

@Database(
    entities = [GalaxiesModel::class, BlackHoleModel::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(
    ConverterPosition::class,
)
abstract class MyRoomDatabase : RoomDatabase() {
    abstract fun shipDao(): GalaxiesDao
    abstract fun positionDao(): PositionDao

    @Inject
    internal lateinit var myRoomDatabase: MyRoomDatabase

    companion object {
        internal const val DB_NAME = "DB_NAME"
    }

    fun deleteAll() {
        myRoomDatabase.clearAllTables()
    }
}