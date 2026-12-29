package com.nicos.sampleandroidtvapp.data.galaxies_data_model

import com.nicos.sampleandroidtvapp.data.galaxies_inner_list_data_model.GalaxiesInnerListDataModel
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel

data class GalaxiesDataModel(var galaxiesInnerListDataModelList: MutableList<GalaxiesInnerListDataModel>) {

    companion object {
        fun createGalaxiesDataModel(galaxiesModelList: MutableList<GalaxiesModel>): MutableList<GalaxiesDataModel> {
            return mutableListOf<GalaxiesDataModel>().apply {
                (0 until 10).forEach { _ ->
                    val galaxiesInnerListDataModelList = mutableListOf<GalaxiesInnerListDataModel>()
                    galaxiesModelList.forEachIndexed { index, it ->
                        galaxiesInnerListDataModelList.add(
                            GalaxiesInnerListDataModel(
                                galaxiesModel = it,
                            )
                        )
                    }
                    add(GalaxiesDataModel(galaxiesInnerListDataModelList = galaxiesInnerListDataModelList))
                }
            }
        }
    }
}
