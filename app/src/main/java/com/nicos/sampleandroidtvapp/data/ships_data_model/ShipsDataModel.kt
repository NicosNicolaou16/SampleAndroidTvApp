package com.nicos.sampleandroidtvapp.data.ships_data_model

import com.nicos.sampleandroidtvapp.data.ships_inner_list_data_model.ShipsInnerListDataModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel

data class ShipsDataModel(var shipsInnerListDataModelList: MutableList<ShipsInnerListDataModel>) {

    companion object {
        fun createShipsDataModel(galaxiesModelList: MutableList<GalaxiesModel>): MutableList<ShipsDataModel> {
            return mutableListOf<ShipsDataModel>().apply {
                (0 until 10).forEach { _ ->
                    val shipsInnerListDataModelList = mutableListOf<ShipsInnerListDataModel>()
                    galaxiesModelList.forEachIndexed { index, it ->
                        shipsInnerListDataModelList.add(
                            ShipsInnerListDataModel(
                                galaxiesModel = it,
                            )
                        )
                    }
                    add(ShipsDataModel(shipsInnerListDataModelList = shipsInnerListDataModelList))
                }
            }
        }
    }
}
