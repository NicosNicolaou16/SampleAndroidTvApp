package com.nicos.sampleandroidtvapp.room_database.galaxies

import androidx.room.Embedded
import androidx.room.Relation

/**
 * One to One relationship
 * */
data class GalaxyAndBlackHoleModel(
    @Embedded
    var galaxiesModel: GalaxiesModel,
    @Relation(
        parentColumn = "id",
        entityColumn = "galaxyId"
    )
    var blackHoleModel: BlackHoleModel?
)