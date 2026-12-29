package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.nicos.sampleandroidtvapp.room_database.init_database.MyRoomDatabase

@Entity(indices = [Index(value = ["galaxyId"], unique = true)])
data class BlackHoleModel(
    @PrimaryKey
    var id: Long,
    var name: String?,
    var mass_solar: Double?,
    var image: String?,
    var galaxyId: Long
) {

    constructor() : this(-1, null, null, null, -1)

    companion object {
        suspend fun insertTheBlackHole(
            blackHoleModel: BlackHoleModel,
            myRoomDatabase: MyRoomDatabase
        ) {
            myRoomDatabase.blackHoleDao().insertOrReplaceObject(blackHoleModel)
        }
    }
}