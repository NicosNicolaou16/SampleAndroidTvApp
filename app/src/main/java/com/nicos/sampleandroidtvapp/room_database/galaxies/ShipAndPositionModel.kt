package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Embedded
import androidx.room.Relation

/**
 * One to One relationship
 * */
data class ShipAndPositionModel(
    @Embedded
        var blackHoleModel: BlackHoleModel,
    @Relation(
                parentColumn = "position_id",
                entityColumn = "positionId"
        )
        var galaxiesModel: GalaxiesModel
) {
}