package com.nicos.sampleandroidtvapp.room_database.type_converter

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nicos.sampleandroidtvapp.room_database.galaxies.BlackHoleModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.PlanetsModel

class ConverterBlackHole {

    @TypeConverter
    fun fromStringToBlackHole(value: String?): BlackHoleModel? {
        return Gson().fromJson(value, object : TypeToken<BlackHoleModel>() {}.type)
    }

    @TypeConverter
    fun fromBlackHoleToString(blackHoleModel: BlackHoleModel?): String? =
        Gson().toJson(blackHoleModel)
}