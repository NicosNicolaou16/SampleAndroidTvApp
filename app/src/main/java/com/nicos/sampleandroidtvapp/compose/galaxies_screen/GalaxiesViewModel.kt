package com.nicos.sampleandroidtvapp.compose.galaxies_screen

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nicos.sampleandroidtvapp.data.galaxies_data_model.GalaxiesDataModel
import com.nicos.sampleandroidtvapp.data.repositories.galaxies_repository.GalaxiesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalaxiesViewModel @Inject constructor() : ViewModel() {

    var galaxiesDataModelStateFlow = MutableStateFlow<MutableList<GalaxiesDataModel>>(mutableListOf())
    val loading = MutableLiveData<Boolean>()
    val error = MutableLiveData<String>()

    init {
        requestForGalaxiesData()
        offline()
    }

    @Inject
    internal lateinit var galaxiesRepository: GalaxiesRepository

    private fun requestForGalaxiesData() = viewModelScope.launch(Dispatchers.Main) {
        loading.value = true
        flow {
            val galaxiesList =
                galaxiesRepository.fetchGalaxiesData() //get the data from the server
            val galaxiesDataModel = GalaxiesDataModel.createGalaxiesDataModel(galaxiesList)
            emit(galaxiesDataModel)
        }.flowOn(Dispatchers.IO)
            .catch { e ->
                loading.value = false
                error.value = e.message.toString()
            }.collect {
                loading.value = false
                galaxiesDataModelStateFlow.value = it
            }
    }

    private fun offline() = viewModelScope.launch(Dispatchers.Main) {
        loading.value = true
        flow {
            val galaxiesList =
                galaxiesRepository.queryToGetAllGalaxies() //get the data from the local database
            emit(GalaxiesDataModel.createGalaxiesDataModel(galaxiesList))
        }.flowOn(Dispatchers.IO)
            .catch { e ->
                loading.value = false
                error.value = e.message.toString()
            }.collect {
                loading.value = false
                galaxiesDataModelStateFlow.value = it
            }
    }
}